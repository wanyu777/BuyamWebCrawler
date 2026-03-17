package com.example.webcrawler.controllers;

import com.example.webcrawler.DTOs.LoginRequest;
import com.example.webcrawler.entities.User;
import com.example.webcrawler.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public User signup(@RequestBody User user){
        return userService.signup(user);
    }


    @PostMapping("/login")
    public Map<String, String> login(@RequestBody LoginRequest loginRequest){
        String token = userService.login(loginRequest.getEmail(), loginRequest.getPassword());
        return Map.of("token", token);
    }


    @GetMapping
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }



}
