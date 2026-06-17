package com.wbw.mapper;

import com.wbw.pojo.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserMapper {
    public void insertUser(User user);
    public User login(User user);

    public User loginNumber(User user);

    public  List<User> AllUser();

    public void UserDelete(int uID);

    public User  getUser(int uID);

    public void   UPDATEUSER(User user);

    public List<User> choose(User user);

    // 根据用户名查询用户，不用传密码
    User selectUserByUNumber(@Param("uNumber") String uNumber);

}
