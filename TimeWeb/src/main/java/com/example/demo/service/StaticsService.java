package com.example.demo.service;

import com.example.demo.entity.CheckStatics;
import com.example.demo.entity.TodoStatics;

import java.sql.Date;
import java.sql.Time;
import java.util.List;

public interface StaticsService {
    List<CheckStatics> listCheckStatics(int id, Date checkDate, int pageSize, int offset);

    int countAll(int id, Date checkDate);

    List<TodoStatics> listTodoStatics(int id, Date todoDate);

    int addCheckStatics(int id, int checkId, Date checkDate, Time checkTime);

    int addTodoStatics(int id, int todoId, Date todoDate, Time startTime, Time endTime);

    int deleteCheckStatics(int sId);
}
