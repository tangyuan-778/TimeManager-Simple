package com.example.demo.mapper;

import com.example.demo.entity.Todo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface TodoMapper {
    List<Todo> listTodo(int id,int pageSize,int offset);//查找所有用户

    int countAll(int id);

    int addTodo(int id,String todoName,int timeType,int timeNum,int setDay,int setTime);

    int deleteTodo(int todoId);

    Todo findByTodoId(int todoId);

    int updateTodo(int todoId, String todoName, int timeType, int timeNum, int setDay, int setTime);
}
