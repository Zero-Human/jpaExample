package com.example.demo.service;

import com.example.demo.Entity.User;
import com.example.demo.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    @Transactional
    public User save(){
        User user = User.builder()
                        .email("test@test.com")
                        .phone("01000000000")
                        .role("user")
                        .name("홍길동")
                        .build();
        return userRepository.save(user);
    }
    @Transactional
    public User findById(Long id){
        return userRepository.findById(id).orElse(User.builder().build());
    }
}
