package com.example.demo.service;


import com.example.demo.entity.User;

import java.util.List;

//这是接口声明
public interface UserService {
    List<User> findAll();

    List<User> findUser(String account, String password);

    int register(String account, String username, String password, String headImage, String sign);

    int update(int id,String username, String sign);
}
