package com.example.demo.service;

import com.example.demo.Enum.AlarmType;
import org.springframework.stereotype.Component;

@Component
public class Slack implements Alarm {

    @Override
    public Boolean isRight(AlarmType alarmType) {
        return AlarmType.SLACK.equals(alarmType);
    }

    @Override
    public String send() {
        return "slack Send";
    }
}
