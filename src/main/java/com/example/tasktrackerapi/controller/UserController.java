package com.example.tasktrackerapi.controller;

import com.example.tasktrackerapi.entity.User;
import com.example.tasktrackerapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * Получить список всех пользователей.
     * Аспект LoggingAspect автоматически залогирует этот вызов.
     */
    @GetMapping
    public List<User> getAll() {
        return userService.findAll();
    }

    /**
     * Создать нового пользователя.
     * @ResponseStatus(HttpStatus.CREATED) гарантирует возврат кода 201 вместо 200.
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User create(@RequestBody User user) {
        return userService.create(user);
    }
}
