package com.example.demo.mapper;

import com.example.demo.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper {
    List<User> findAll();//查找所有用户

    List<User> login();

    List<User> findUser(String account, String password);

    int register(String account, String username, String password, String headImage, String sign);

    int update(int id,String username, String sign);
}
