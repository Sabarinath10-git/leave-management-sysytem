package com.example.demo.service;

import com.example.demo.dto.loginreq;
import com.example.demo.entity.user;
import com.example.demo.jwtutil;
import com.example.demo.repository.userrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class userserv{

    @Autowired
    private userrepo userRepository;
    @Autowired
    private jwtutil jwtUtil;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public user register(user user) {

        user.setPassword(
                encoder.encode(user.getPassword())
        );

        return userRepository.save(user);
    }
    public String login(loginreq request) {

        user user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (encoder.matches(request.getPassword(), user.getPassword())) {
            return jwtUtil.generateToken(
                    user.getUsername(),
                    user.getRole()
            );
        }

        throw new RuntimeException("Invalid password");
    }
}
