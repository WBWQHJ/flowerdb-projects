package com.wbw.service;

import com.wbw.pojo.User;

import java.util.List;

public interface UserService {
    public void insertUser(User user);

    public User login(User user);

    public User loginNumber(User user);

   public List<User> AllUser();

    public void UserDelete(int uID);

    public User  getUser(int uID);

    public void UPDATEUSER(User user);

    public List<User> choose(User user);

    User selectUserByUNumber(String uNumber);
}
