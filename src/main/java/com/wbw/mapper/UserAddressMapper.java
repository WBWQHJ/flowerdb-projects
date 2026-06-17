package com.wbw.mapper;

import com.wbw.pojo.UserAddress;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserAddressMapper {

    /** 插入一条地址 */
    int insertAddress(UserAddress address);

    /** 根据地址ID和用户ID删除（确保只能删自己的） */
    int deleteAddress(@Param("id") Integer id, @Param("userId") Integer userId);

    /** 更新地址信息 */
    int updateAddress(UserAddress address);

    /** 查询用户的所有地址（按默认优先、更新时间倒序） */
    List<UserAddress> selectAddressByUserId(@Param("userId") Integer userId);

    /** 查询用户的默认地址 */
    UserAddress selectDefaultAddressByUserId(@Param("userId") Integer userId);

    /** 清除用户所有地址的默认标记 */
    int clearDefaultByUserId(@Param("userId") Integer userId);

    /** 将指定地址设为默认 */
    int setDefaultById(@Param("id") Integer id);
}