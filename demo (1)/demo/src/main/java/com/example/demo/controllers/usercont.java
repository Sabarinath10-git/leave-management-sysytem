package com.example.demo.controllers;

import com.example.demo.dto.loginreq;
import com.example.demo.entity.user;
import com.example.demo.service.userserv;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class usercont {

    @Autowired
    private userserv userService;

    @PostMapping("/register")
    public user register(@RequestBody user user) {
        return userService.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody loginreq request) {
        return userService.login(request);
    }
}