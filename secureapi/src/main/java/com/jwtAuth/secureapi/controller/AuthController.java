package com.jwtAuth.secureapi.controller;

import com.jwtAuth.secureapi.entity.User;
import com.jwtAuth.secureapi.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    AuthService service;

    // SIGNUP
    @PostMapping("/signup")
    public String signup(@RequestBody User user) {
        return service.signup(user);
    }

    // LOGIN
    @PostMapping("/login")
    public String login(@RequestBody User req) {

        return service.login(req.getUsername(), req.getPassword());
    }

    // LOGOUT
    @PostMapping("/logout")
    public String logout(Authentication auth, @RequestHeader("Authorization") String jwt) {
        System.out.println(auth.getName());
        return service.logout(jwt);
    }
}
