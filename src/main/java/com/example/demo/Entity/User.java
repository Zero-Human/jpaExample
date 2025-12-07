package com.example.demo.Entity;

import com.example.demo.Converter.CryptoConverter;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@AllArgsConstructor
@Getter
@Convert(converter = CryptoConverter.class, attributeName = "phone")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "email")
    private String email;

    @Column(name = "name")
    private String name;

    @Column(name = "phone")
    @Convert(converter = CryptoConverter.class)
    private String phone;

    @Column(name = "role")
    private String role;

    public User(){

    }

}
