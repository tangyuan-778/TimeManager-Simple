package com.example.demo.entity;

public class Check {
    int checkId;
    int id;
    String checkName;
    String checkType;
    int alertHour;
    int alertMinute;

    public int getCheckId() {
        return checkId;
    }

    public void setCheckId(int checkId) {
        this.checkId = checkId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCheckName() {
        return checkName;
    }

    public void setCheckName(String checkName) {
        this.checkName = checkName;
    }

    public String getCheckType() {
        return checkType;
    }

    public void setCheckType(String checkType) {
        this.checkType = checkType;
    }

    public int getAlertHour() {
        return alertHour;
    }

    public void setAlertHour(int alertHour) {
        this.alertHour = alertHour;
    }

    public int getAlertMinute() {
        return alertMinute;
    }

    public void setAlertMinute(int alertMinute) {
        this.alertMinute = alertMinute;
    }
}
