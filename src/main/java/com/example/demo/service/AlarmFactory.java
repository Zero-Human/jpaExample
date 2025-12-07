package com.example.demo.service;


import com.example.demo.Enum.AlarmType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@RequiredArgsConstructor
@Component
public class AlarmFactory {
    private final List<Alarm> alarmList;
    private final Alarm defaultAlarm;

    public Alarm getAlarm(AlarmType alarmType){

        return alarmList.stream()
                            .filter(e->e.isRight(alarmType))
                            .findFirst()
                            .orElse(defaultAlarm);
    }
}
