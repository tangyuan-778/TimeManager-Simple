package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;//逻辑层声明

    @RequestMapping("/findAll")
    public List<User> findAll(){
        return userService.findAll();
    }

    @RequestMapping("/login")
    public List<User> login(String account,String password){
        return userService.findUser(account,password);//获取参数
    }

    @RequestMapping("/register")
    public int register(String account,String username,String password,String headImage,String sign){
        return userService.register(account,username,password,headImage,sign);
    }

    @RequestMapping("/update")
    public int update(int id,String username,String sign){
        return userService.update(id,username,sign);
    }
}
