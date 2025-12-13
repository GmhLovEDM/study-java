package com.itheima.controller;

import com.itheima.domain.Result;
import com.itheima.domain.User;
import com.itheima.service.UserService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService; // Spring 会自动注入
    }

    @RequestMapping("/test")
    public User findById(Integer id) {
        return userService.findById(id);
    }

    @PostMapping("/register")
    public Result<User> register(@RequestBody @Validated User user) {
        User createdUser = userService.register(user.getUsername(), user.getPassword());
        return Result.success(createdUser);
    }
}
