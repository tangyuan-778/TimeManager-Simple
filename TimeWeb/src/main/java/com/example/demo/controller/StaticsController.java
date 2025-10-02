package com.example.demo.controller;

import com.example.demo.entity.CheckStatics;
import com.example.demo.entity.TodoStatics;
import com.example.demo.service.StaticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Date;
import java.sql.Time;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/statics")
public class StaticsController {
    @Autowired
    private StaticsService staticsService;

    @RequestMapping("/listCheckStatics")
    public List<CheckStatics> listCheckStatics(int id, Date checkDate,int pageSize, int pageIndex){
        int offset=pageSize*(pageIndex-1);//偏移量
        return staticsService.listCheckStatics(id,checkDate,pageSize,offset);
    }

    @RequestMapping("/addCheckStatics")
    public int addCheckStatics(int id, int checkId, Date checkDate, Time checkTime){
        return staticsService.addCheckStatics(id,checkId,checkDate,checkTime);
    }

    @RequestMapping("/deleteCheckStatics")
    public int deleteCheckStatics(int sId){
        return staticsService.deleteCheckStatics(sId);
    }

    @RequestMapping("/listTodoStatics")
    public List<TodoStatics> listTodoStatics(int id, Date todoDate){
        return staticsService.listTodoStatics(id,todoDate);
    }

    @RequestMapping("/addTodoStatics")
    public int addTodoStatics(int id,int todoId,Date todoDate,Time startTime,Time endTime){
        return staticsService.addTodoStatics(id,todoId,todoDate,startTime,endTime);
    }

    @RequestMapping("/countAll")
    public Map countAll(int id,Date checkDate){
        int total=staticsService.countAll(id,checkDate);//获待办数
        Map<String,Object> map=new HashMap<String, Object>();
        map.put("total",total);//放进待办数
        return map;
    }

}
