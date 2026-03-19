package com.example.webcrawler.service;

import com.example.webcrawler.entities.User;
import com.example.webcrawler.repositories.UserRepository;
import com.example.webcrawler.security.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImplement implements UserService {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    public UserServiceImplement(UserRepository userRepository, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public User signup(User user) {
        if(userRepository.existsByEmail(user.getEmail())){
            throw new RuntimeException("Email already exist!");
        }

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        user.setPassword(encoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    @Override
    public String login(String email, String password) {
        Optional<User> userOptional = userRepository.findByEmail(email);
        if(userOptional.isEmpty()){
            throw new RuntimeException("Invalid email or password");
        }


        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        User user = userOptional.get();
        if(!encoder.matches(password, user.getPassword())){
            throw new RuntimeException("Password mismatch");
        }
        return jwtUtil.generateToken(user.getEmail());
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

}
