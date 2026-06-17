package com.wbw.service;

import com.wbw.pojo.UserAddress;
import java.util.List;

public interface UserAddressService {

    /** 添加地址（若为默认或首次添加则自动处理唯一默认） */
    void insertAddress(UserAddress address);

    /** 修改地址（若修改为默认，则自动清除用户其他默认地址） */
    void updateAddress(UserAddress address);

    /** 删除地址（自动处理默认地址的转移） */
    void deleteAddress(Integer addressId, Integer userId);

    /** 获取用户所有地址 */
    List<UserAddress> getUserAddresses(Integer userId);

    /** 获取用户默认地址 */
    UserAddress getDefaultAddress(Integer userId);

    /** 设置默认地址 */
    void setDefaultAddress(Integer addressId, Integer userId);
}