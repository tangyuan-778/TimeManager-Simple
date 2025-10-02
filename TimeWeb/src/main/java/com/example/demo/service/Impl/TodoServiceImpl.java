package com.example.demo.service.Impl;

import com.example.demo.entity.Todo;
import com.example.demo.entity.User;
import com.example.demo.mapper.TodoMapper;
import com.example.demo.mapper.UserMapper;
import com.example.demo.service.TodoService;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

//接口实现，声明和实现分开是为了方便团队合作
@Service("todoService")
public class TodoServiceImpl implements TodoService {

    @Autowired
    private TodoMapper todoMapper;//声明对象,autowired自动绑定

    @Override
    public List<Todo> listTodo(int id,int pageSize,int offset) {
        return todoMapper.listTodo(id,pageSize,offset);
    }

    @Override
    public int countAll(int id) {
        return todoMapper.countAll(id);
    }

    @Override
    public int addTodo(int id, String todoName, int timeType, int timeNum, int setDay, int setTime) {
        return todoMapper.addTodo(id,todoName,timeType,timeNum,setDay,setTime);
    }

    @Override
    public int updateTodo(int todoId, String todoName, int timeType, int timeNum, int setDay, int setTime) {
        return todoMapper.updateTodo(todoId,todoName,timeType,timeNum,setDay,setTime);
    }

    @Override
    public int deleteTodo(int todoId) {
        return todoMapper.deleteTodo(todoId);
    }

    @Override
    public Todo findByTodoId(int todoId) {
        return todoMapper.findByTodoId(todoId);
    }
}
