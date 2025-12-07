package com.example.demo.service;

import com.example.demo.Enum.AlarmType;
import org.springframework.stereotype.Component;

@Component
public class Kakao implements Alarm {
    @Override
    public Boolean isRight(AlarmType alarmType) {
        return AlarmType.KAKAO.equals(alarmType);
    }

    @Override
    public String send() {
        return "Kakao Send";
    }
}
