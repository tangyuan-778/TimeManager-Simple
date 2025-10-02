package com.example.demo.service.Impl;

import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

//接口实现，声明和实现分开是为了方便团队合作
@Service("userService")
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;//声明对象,autowired自动绑定

    @Override
    public List<User> findAll() {
        return userMapper.findAll();
    }

    @Override
    public List<User> findUser(String account, String password) {
        return userMapper.findUser(account,password);
    }

    @Override
    public int register(String account, String username, String password, String headImage, String sign) {
        return userMapper.register(account,username,password,headImage,sign);
    }

    @Override
    public int update(int id,String username, String sign) {
        return userMapper.update(id,username,sign);
    }
}
