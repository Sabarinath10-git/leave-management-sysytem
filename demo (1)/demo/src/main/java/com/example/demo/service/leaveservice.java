package com.example.demo.service;

import com.example.demo.entity.leavent;
import com.example.demo.repository.leaverepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
public class leaveservice {
    @Autowired
    private leaverepo leaveRepository;

    public leavent applyLeave(leavent leave) {
        leave.setStatus("PENDING");
        return leaveRepository.save(leave);
    }

    public List<leavent> getAllLeaves() {
        return leaveRepository.findAll();
    }
    public leavent getbyid( Long id) {
        return  leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));
    }
    public List<leavent> getempbyid(Long id ) {
        return leaveRepository.findByEmployee_Id(id);
    }
    public leavent updateLeave(Long id, leavent newLeave) {

        leavent oldLeave = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        oldLeave.setFromDate(newLeave.getFromDate());
        oldLeave.setToDate(newLeave.getToDate());
        oldLeave.setReason(newLeave.getReason());

        return leaveRepository.save(oldLeave);
    }
    public String deleteLeave(Long id) {

        leavent leave = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leaveRepository.delete(leave);

        return "Leave deleted successfully";
    }
}
