package com.example.demo.service;

import com.example.demo.entity.leavent;
import com.example.demo.repository.leaverepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class leaveappservice {
    @Autowired
    private leaverepo leaverepo;
    public leavent approveLeave(Long id) {
        leavent leave = leaverepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus("APPROVED");

        return leaverepo.save(leave);
    }

    public leavent rejectLeave(Long id) {
        System.out.println("REJECT CONTROLLER HIT");
        leavent leave = leaverepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus("REJECTED");

        return leaverepo.save(leave);
    }
}
