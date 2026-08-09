package com.movielab.movielab.service;

import com.movielab.movielab.dto.RegisterResponse;
import com.movielab.movielab.entity.Role;
import com.movielab.movielab.entity.User;
import com.movielab.movielab.exception.InvalidPasswordException;
import com.movielab.movielab.exception.UserAlreadyExistsException;
import com.movielab.movielab.exception.UserNotFoundException;
import com.movielab.movielab.repository.UserRepository;
import io.jsonwebtoken.Jwt;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.movielab.movielab.dto.LoginRequest;
import com.movielab.movielab.dto.LoginResponse;
import com.movielab.movielab.util.JwtUtil;

import java.util.List;
@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;


    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public RegisterResponse registerUser(User user){

        if(userRepository.existsByEmail(user.getEmail())){
            throw new UserAlreadyExistsException("Email already exists");
        }

        if(userRepository.existsByUsername(user.getUsername())){
            throw new UserAlreadyExistsException("Username already exists");
        }

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );



        User savedUser = userRepository.save(user);

        return new RegisterResponse(
                savedUser.getId(),
                savedUser.getFullName(),
                savedUser.getUsername(),
                savedUser.getEmail(),
                savedUser.getRole().name()


        );

    }

//authentication
    public LoginResponse login(LoginRequest request){
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(()-> new UserNotFoundException("User not found"));

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new InvalidPasswordException("Invalid password");
        }

//jwt authentication
        String token = jwtUtil.generateToken(
                user.getEmail(), user.getRole().name());

        return new LoginResponse(
                token,
                "Login Successful"
        );

    }

}
