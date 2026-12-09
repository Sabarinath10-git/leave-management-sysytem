package com.example.demo.controllers;

import com.example.demo.entity.leavent;
import com.example.demo.service.leaveservice;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leave")
public class leavecont {

    @Autowired
    private leaveservice leaveService;

    @PostMapping("/apply")
    public leavent applyLeave(@RequestBody @Valid leavent leave) {
        return leaveService.applyLeave(leave);
    }

    @GetMapping("/all")
    public List<leavent> getAllLeaves() {
        return leaveService.getAllLeaves();
    }
    @GetMapping("/allbyid{id}")
    public leavent getAllleavesbyid(@PathVariable Long id) {
        return leaveService.getbyid(id);
    }
    @GetMapping("/employee/{id}")
    public List<leavent> getempbyid(@PathVariable Long id) {
        return leaveService.getempbyid(id);
    }
    @PutMapping("/{id}")
    public leavent updateLeave(
            @PathVariable Long id,
            @RequestBody leavent newLeave) {

        return leaveService.updateLeave(id, newLeave);
    }
    @DeleteMapping("/{id}")
    public String deleteLeave(@PathVariable Long id) {
        return leaveService.deleteLeave(id);
    }
}