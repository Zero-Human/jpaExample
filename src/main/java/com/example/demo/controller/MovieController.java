package com.example.demo.controller;


import com.example.demo.Entity.Movie;
import com.example.demo.Entity.User;
import com.example.demo.Enum.AlarmType;
import com.example.demo.repository.MovieRepository;
import com.example.demo.service.Alarm;
import com.example.demo.service.AlarmFactory;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movie")
@RequiredArgsConstructor
public class MovieController {

    private final MovieRepository movieRepository;

    @GetMapping("/1")
    public ResponseEntity<List<String>> getPostById1(@RequestParam(required = false) String actorName) {
        return ResponseEntity
                .ok()
                .body(movieRepository.findMovieByActorName(actorName));
    }
    @GetMapping("/2")
    public ResponseEntity<List<String>> getPostById2(@RequestParam(required = false) String actorName) {
        return ResponseEntity
                .ok()
                .body(movieRepository.findMovieByActorName2(actorName));
    }
    @GetMapping("/3")
    public ResponseEntity<List<String>> getPostById3(@RequestParam(required = false) String actorName) {
        return ResponseEntity
                .ok()
                .body(movieRepository.findMovieByActorName3(actorName));
    }
    @GetMapping("/seedData")
    public void seedData() {
        movieRepository.seedData();

        movieRepository.seedData2();
    }
}
