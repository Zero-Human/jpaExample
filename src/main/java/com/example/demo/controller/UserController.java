package com.example.demo.controller;


import com.example.demo.Entity.User;
import com.example.demo.Enum.AlarmType;
import com.example.demo.service.Alarm;
import com.example.demo.service.AlarmFactory;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    private final AlarmFactory alarmFactory;
    @GetMapping("create/{id}")
    public ResponseEntity<User> createUser(@PathVariable long id) {
        return ResponseEntity
                .ok()
                .body(userService.save());
    }
    @GetMapping("get/{id}")
    public ResponseEntity<User> getPostById(@PathVariable long id) {
        return ResponseEntity
                .ok()
                .body(userService.findById(id));
    }
    @GetMapping("animal/{animal}")
    public ResponseEntity<String> getByAnimal(@PathVariable String animal) {
        AlarmType animaltype = null;
        if(AlarmType.KAKAO.name().equals(animal)){
            animaltype = AlarmType.KAKAO;
        } else if(AlarmType.SLACK.name().equals(animal)){
            animaltype = AlarmType.SLACK;
        } else if(AlarmType.EMAIL.name().equals(animal)){
            animaltype = AlarmType.EMAIL;
        }
        Alarm alarm = alarmFactory.getAlarm(animaltype);

        return ResponseEntity
                .ok()
                .body(alarm.send());
    }
}
