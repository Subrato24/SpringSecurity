package com.jwtAuth.secureapi.service;

import com.jwtAuth.secureapi.entity.Token;
import com.jwtAuth.secureapi.entity.User;
import com.jwtAuth.secureapi.repository.TokenRepository;
import com.jwtAuth.secureapi.repository.UserRepository;
import com.jwtAuth.secureapi.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    UserRepository userRepo;

    @Autowired
    TokenRepository tokenRepo;

    @Autowired
    JwtUtil jwtUtil;

    @Autowired
    PasswordEncoder encoder;

    public String signup(User user) {

        if (userRepo.findByUsername(user.getUsername()).isPresent()) {
            return "Username already exists";
        }

        user.setPassword(
                encoder.encode(user.getPassword())
        );
        userRepo.save(user);

        return "User Registered Successfully";
    }

    public String login(String username, String password) {

        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (encoder.matches(password, user.getPassword())) {

            String jwt = jwtUtil.generateToken(username);

            Token token = new Token();
            token.setToken(jwt);
            token.setLoggedOut(false);
            token.setUser(user);

            tokenRepo.save(token);

            return jwt;
        }

        return "Invalid Password";
    }

    public String logout(String jwt) {

        jwt = jwt.replace("Bearer ", "");

        Token token = tokenRepo.findByToken(jwt)
                .orElseThrow(() -> new RuntimeException("Token not found"));

        token.setLoggedOut(true);
        tokenRepo.save(token);

        return "Logged Out Successfully";
    }
}