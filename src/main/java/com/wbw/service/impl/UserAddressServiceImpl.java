package com.wbw.service.impl;

import com.wbw.mapper.UserAddressMapper;
import com.wbw.pojo.UserAddress;
import com.wbw.service.UserAddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserAddressServiceImpl implements UserAddressService {

    @Autowired
    private UserAddressMapper userAddressMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void insertAddress(UserAddress address) {
        // 如果新增的地址要求是默认地址，则先清除该用户原有的默认地址
        if (address.getIsDefault() != null && address.getIsDefault() == 1) {
            userAddressMapper.clearDefaultByUserId(address.getUserId());
        } else {
            // 如果用户还没有任何地址，则自动将新增地址设为默认
            List<UserAddress> existing = userAddressMapper.selectAddressByUserId(address.getUserId());
            if (existing == null || existing.isEmpty()) {
                address.setIsDefault(1);
            } else {
                address.setIsDefault(0);
            }
        }
        userAddressMapper.insertAddress(address);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateAddress(UserAddress address) {
        // 如果要将该地址改为默认，先清除该用户其他默认地址
        if (address.getIsDefault() != null && address.getIsDefault() == 1) {
            userAddressMapper.clearDefaultByUserId(address.getUserId());
        }
        userAddressMapper.updateAddress(address);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteAddress(Integer addressId, Integer userId) {
        // 先查出要删除的地址
        List<UserAddress> all = userAddressMapper.selectAddressByUserId(userId);
        UserAddress toDelete = null;
        for (UserAddress addr : all) {
            if (addr.getId().equals(addressId)) {
                toDelete = addr;
                break;
            }
        }
        if (toDelete == null) {
            throw new RuntimeException("地址不存在或无权操作");
        }
        // 执行删除
        int rows = userAddressMapper.deleteAddress(addressId, userId);
        if (rows == 0) {
            throw new RuntimeException("删除失败");
        }
        // 如果删除的是默认地址，且还有其他地址，则自动将第一个设为默认
        if (toDelete.getIsDefault() == 1) {
            List<UserAddress> remaining = userAddressMapper.selectAddressByUserId(userId);
            if (remaining != null && !remaining.isEmpty()) {
                userAddressMapper.setDefaultById(remaining.get(0).getId());
            }
        }
    }

    @Override
    public List<UserAddress> getUserAddresses(Integer userId) {
        return userAddressMapper.selectAddressByUserId(userId);
    }

    @Override
    public UserAddress getDefaultAddress(Integer userId) {
        return userAddressMapper.selectDefaultAddressByUserId(userId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void setDefaultAddress(Integer addressId, Integer userId) {
        // 先清除用户所有默认标记
        userAddressMapper.clearDefaultByUserId(userId);
        // 再将指定地址设为默认
        userAddressMapper.setDefaultById(addressId);
    }
}