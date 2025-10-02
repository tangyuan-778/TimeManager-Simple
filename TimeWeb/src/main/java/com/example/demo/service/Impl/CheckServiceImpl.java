package com.example.demo.service.Impl;

import com.example.demo.entity.Check;
import com.example.demo.entity.Check;
import com.example.demo.mapper.CheckMapper;
import com.example.demo.service.CheckService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("checkService")
public class CheckServiceImpl implements CheckService {

    @Autowired
    private CheckMapper checkMapper;

    @Override
    public List<Check> listCheck(int id, int pageSize, int offset) {
        return checkMapper.listCheck(id,pageSize,offset);
    }

    @Override
    public int countAll(int id) {
        return checkMapper.countAll(id);
    }

    @Override
    public int addCheck(int id, String checkName, String checkType, int alertHour,int alertMinute) {
        return checkMapper.addCheck(id,checkName,checkType,alertHour,alertMinute);
    }

    @Override
    public int deleteCheck(int checkId) {
        return checkMapper.deleteCheck(checkId);
    }

    @Override
    public Check findByCheckId(int checkId) {
        return checkMapper.findByCheckId(checkId);
    }

    @Override
    public int updateCheck(int checkId, String checkName, String checkType, int alertHour,int alertMinute) {
        return checkMapper.updateCheck(checkId,checkName,checkType,alertHour,alertMinute);
    }
}
