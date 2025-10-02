package com.example.demo.mapper;

import com.example.demo.entity.Check;
import com.example.demo.entity.Check;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CheckMapper {
    List<Check> listCheck(int id, int pageSize, int offset);

    int countAll(int id);

    int addCheck(int id, String checkName, String checkType, int alertHour,int alertMinute);

    int deleteCheck(int checkId);

    Check findByCheckId(int checkId);

    int updateCheck(int checkId, String checkName, String checkType, int alertHour,int alertMinute);
}
