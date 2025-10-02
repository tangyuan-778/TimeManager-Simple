package com.example.demo.service;


import com.example.demo.entity.Todo;
import com.example.demo.entity.User;

import java.util.List;
import java.util.Map;

//这是接口声明
public interface TodoService {
    List<Todo> listTodo(int id,int pageSize,int offset);

    int countAll(int id);

    int addTodo(int id,String todoName,int timeType,int timeNum,int setDay,int setTime);

    int deleteTodo(int todoId);

    Todo findByTodoId(int todoId);

    int updateTodo(int todoId, String todoName, int timeType, int timeNum, int setDay, int setTime);
}
