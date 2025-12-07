package com.example.demo.service;

import com.example.demo.Enum.AlarmType;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Email implements Alarm {
    @Override
    public Boolean isRight(AlarmType alarmType) {
        return AlarmType.EMAIL.equals(alarmType);
    }

    @Override
    public String send() {
        return "email send";
    }
}
