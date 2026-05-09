package com.example.tasktrackerapi.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "users") // "user" - зарезервированное слово в некоторых БД, лучше "users"
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String email;
}