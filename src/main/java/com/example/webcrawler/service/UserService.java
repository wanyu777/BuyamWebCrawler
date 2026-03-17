package com.example.webcrawler.service;


import com.example.webcrawler.entities.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    User signup(User user);
    String login(String email, String password);
    List<User> getAllUsers();
}
