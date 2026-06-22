package com.atif.spring_security.controller;

import com.atif.spring_security.model.User;
import com.atif.spring_security.repository.UserRepository;
import com.atif.spring_security.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {
    @Autowired
    UserRepository repository;
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    JwtService jwtService;

    BCryptPasswordEncoder encoder= new BCryptPasswordEncoder(10);

    @PostMapping("/public/register")
    public User registerUser(@RequestBody User user){
        user.setPassword(encoder.encode(user.getPassword()));
        repository.save(user);
        return user;
    }

    @PostMapping("/public/login")
    public String login(@RequestBody User user){
        System.out.println("Enter");
        Authentication auth =authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));
        System.out.println(auth.isAuthenticated());
        if(auth.isAuthenticated())
            return jwtService.generateToken(user.getUsername());
        else
            return "Failed Login";
    }

    @GetMapping("/public/users")
    public List<User> getUsers(){
        return repository.findAll();
    }
}
