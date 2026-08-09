package com.movielab.movielab.controller;

import com.movielab.movielab.dto.RegisterResponse;
import com.movielab.movielab.entity.User;
import com.movielab.movielab.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("http://localhost:5173")

public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/register")
    public RegisterResponse registerUser(@RequestBody User user){
        return userService.registerUser(user);
    }



}
