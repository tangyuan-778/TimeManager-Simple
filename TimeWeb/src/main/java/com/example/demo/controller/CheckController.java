package com.example.demo.controller;

import com.example.demo.entity.Check;
import com.example.demo.mapper.CheckMapper;
import com.example.demo.service.CheckService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/check")
public class CheckController {

    @Autowired
    private CheckService checkService;

    @RequestMapping("/listCheck")
    public List<Check> listCheck(int id, int pageSize, int pageIndex){
        int offset=pageSize*(pageIndex-1);//偏移量
        return checkService.listCheck(id,pageSize,offset);
    }

    @RequestMapping("/countAll")
    public Map countAll(int id){
        int total=checkService.countAll(id);//获待办数
        Map<String,Object> map=new HashMap<String, Object>();
        map.put("total",total);//放进待办数
        return map;
    }

    @RequestMapping("/addCheck")
    public int addCheck(int id,String checkName, String checkType, int alertHour,int alertMinute){
        return checkService.addCheck(id,checkName,checkType,alertHour,alertMinute);
    }

    @RequestMapping("/updateCheck")
    public int updateCheck(int checkId, String checkName, String checkType, int alertHour,int alertMinute){
        return checkService.updateCheck(checkId,checkName,checkType,alertHour,alertMinute);
    }

    @RequestMapping("/deleteCheck")
    public int deleteCheck(int checkId){
        return checkService.deleteCheck(checkId);
    }

    @RequestMapping("/findByCheckId")
    public Check findByCheckId(int CheckId){
        return checkService.findByCheckId(CheckId);
    }
}
