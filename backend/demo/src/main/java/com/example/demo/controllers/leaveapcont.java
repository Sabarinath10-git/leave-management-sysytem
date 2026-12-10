package com.example.demo.controllers;

import com.example.demo.entity.leavent;
import com.example.demo.service.leaveappservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class leaveapcont {
    @Autowired
    private leaveappservice leaveappservice;
    @PutMapping("/approve/{id}")
    public leavent approveLeave(@PathVariable Long id) {
        return leaveappservice.approveLeave(id);
    }

    @PutMapping("/reject/{id}")
    public leavent rejectLeave(@PathVariable Long id) {
        return leaveappservice.rejectLeave(id);
    }
}
