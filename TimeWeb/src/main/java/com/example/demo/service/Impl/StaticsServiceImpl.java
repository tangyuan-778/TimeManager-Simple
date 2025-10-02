package com.example.demo.service.Impl;


import com.example.demo.entity.CheckStatics;
import com.example.demo.entity.TodoStatics;
import com.example.demo.mapper.StaticsMapper;
import com.example.demo.service.StaticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.sql.Time;
import java.util.List;

@Service("StaticsService")
public class StaticsServiceImpl implements StaticsService {

    @Autowired
    private StaticsMapper staticsMapper;

    @Override
    public List<CheckStatics> listCheckStatics(int id, Date checkDate, int pageSize, int offset) {
        return staticsMapper.listCheckStatics(id,checkDate,pageSize,offset);
    }

    @Override
    public int countAll(int id, Date checkDate) {
        return staticsMapper.countAll(id,checkDate);
    }

    @Override
    public List<TodoStatics> listTodoStatics(int id, Date todoDate) {
        return staticsMapper.listTodoStatics(id,todoDate);
    }

    @Override
    public int addCheckStatics(int id, int checkId, Date checkDate, Time checkTime) {
        return staticsMapper.addCheckStatics(id,checkId,checkDate,checkTime);
    }

    @Override
    public int addTodoStatics(int id, int todoId, Date todoDate, Time startTime, Time endTime) {
        return staticsMapper.addTodoStatics(id,todoId,todoDate,startTime,endTime);
    }

    @Override
    public int deleteCheckStatics(int sId) {
        return staticsMapper.deleteCheckStatics(sId);
    }
}
