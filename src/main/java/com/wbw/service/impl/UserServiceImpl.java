package com.wbw.service.impl;

import com.wbw.mapper.UserMapper;
import com.wbw.pojo.User;
import com.wbw.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
private UserMapper userMapper;

    @Override
    public void insertUser(User user) {
        this.userMapper.insertUser(user);
    }


    public User login(User user){
        return  this.userMapper.login(user);
    }

    @Override
    public User loginNumber(User user) {
       return this.userMapper.loginNumber(user);
    }

    @Override
    public List<User> AllUser() {
        return this.userMapper.AllUser();
    }

    @Override
    public void UserDelete(int uID) {
        this.userMapper.UserDelete(uID);
    }

    @Override
    public User getUser(int uID) {
        return  this.userMapper.getUser(uID);
    }

    @Override
    public void UPDATEUSER(User user) {
        this.userMapper.UPDATEUSER(user);
    }

    @Override
    public List<User> choose(User user) {
        return this.userMapper.choose(user);
    }

    @Override
    public User selectUserByUNumber(String uNumber) {
        return this.userMapper.selectUserByUNumber(uNumber);
    }
}
