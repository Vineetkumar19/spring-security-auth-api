package com.movielab.movielab.controller;

import com.movielab.movielab.dto.LoginRequest;
import com.movielab.movielab.dto.LoginResponse;
import com.movielab.movielab.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("http://localhost:5173")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        return userService.login(request);

    }

}