package com.example.demo.controller;

import com.example.demo.entity.Todo;
import com.example.demo.entity.User;
import com.example.demo.service.TodoService;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/todo")
public class TodoController {

    @Autowired
    private TodoService todoService;//逻辑层声明

    @RequestMapping("/listTodo")
    public List<Todo> listTodo(int id,int pageSize,int pageIndex){
        int offset=pageSize*(pageIndex-1);//偏移量
        return todoService.listTodo(id,pageSize,offset);
    }

    @RequestMapping("/countAll")
    public Map countAll(int id){
        int total=todoService.countAll(id);//获待办数
        Map<String,Object> map=new HashMap<String, Object>();
        map.put("total",total);//放进待办数
        return map;
    }

    @RequestMapping("/addTodo")
    public int addTodo(int id,String todoName,int timeType,int timeNum,int setDay,int setTime){
        return todoService.addTodo(id,todoName,timeType,timeNum,setDay,setTime);
    }

    @RequestMapping("/updateTodo")
    public int updateTodo(int todoId,String todoName,int timeType,int timeNum,int setDay,int setTime){
        return todoService.updateTodo(todoId,todoName,timeType,timeNum,setDay,setTime);
    }

    @RequestMapping("/deleteTodo")
    public int deleteTodo(int todoId){
        return todoService.deleteTodo(todoId);
    }

    @RequestMapping("/findByTodoId")
    public Todo findByTodoId(int todoId){
        return todoService.findByTodoId(todoId);
    }
}
