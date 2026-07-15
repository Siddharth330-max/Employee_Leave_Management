package com.example.Emp_leave_management.service;

import com.example.Emp_leave_management.dto.LoginRequest;
import com.example.Emp_leave_management.repo.UserRepo;
import com.example.Emp_leave_management.security.JWTService;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.Emp_leave_management.entity.User;
//import org.springframework.security.core.userdetails.User;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.management.remote.JMXAuthenticator;

@Service
public class UserService {

    private final UserRepo repository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JWTService jwtService;

    public UserService(UserRepo repository , PasswordEncoder passwordEncoder , AuthenticationManager authenticationManager , JWTService jwtService){
        this.repository= repository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }


    // Register user
    public User saveUser(User user){

        // Save password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return repository.save(user);
    }

    public String login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        String token = jwtService.generateToken(request.getUsername());
        return token;
    }

//    public User registerUser(User user){
//
//        // Encrypt the passwrd
//        user.setPassword(passwordEncoder.encode(user.getPassword()));
//
//        // Save user to DB
//        return repository.save(user);
//    }
}
