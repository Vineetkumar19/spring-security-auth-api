package com.movielab.movielab.controller;

import com.movielab.movielab.util.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class HomeController {

    private final JwtUtil jwtUtil;

    public HomeController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @GetMapping("/home")
    public String home(
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);

        if (!jwtUtil.validateToken(token, jwtUtil.extractEmail(token))) {
            return "Invalid Token";
        }

        return "Welcome " + jwtUtil.extractEmail(token);
    }

    @GetMapping("/admin")
    public String admin(
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);

        if (!jwtUtil.validateToken(token, jwtUtil.extractEmail(token))) {
            return "Invalid Token";
        }

        //Authorization
        String role = jwtUtil.extractRole(token);

        if (!role.equals("ADMIN")) {
            return "Access Denied";
        }

        return "Welcome Admin " + jwtUtil.extractEmail(token);
    }
}