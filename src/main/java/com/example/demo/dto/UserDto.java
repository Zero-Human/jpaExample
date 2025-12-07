package com.example.demo.dto;


import com.querydsl.core.annotations.QueryProjection;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserDto {
    private String name;
    private String email;

    @QueryProjection// querydsl 의존성이 생긴다. 모든 레이어에 사용하는데 의존성 문제가 있어서....
    public UserDto(String name, String email){
        this.name = name;
        this.email = email;
    }
}
