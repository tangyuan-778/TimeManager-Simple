package com.example.demo.service;


import com.example.demo.entity.Check;
import com.example.demo.entity.Check;

import java.util.List;

//这是接口声明
public interface CheckService {
    List<Check> listCheck(int id, int pageSize, int offset);

    int countAll(int id);

    int addCheck(int id, String checkName, String checkType, int alertHour,int alertMinute);

    int deleteCheck(int checkId);

    Check findByCheckId(int checkId);

    int updateCheck(int checkId, String checkName, String checkType, int alertHour,int alertMinute);
}
