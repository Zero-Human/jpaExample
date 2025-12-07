package com.example.demo.service;


import com.example.demo.Enum.AlarmType;

public interface Alarm {
    Boolean isRight(AlarmType alarmType);

    String send();
}
