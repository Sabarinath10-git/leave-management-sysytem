package com.example.demo.controllers;

import com.example.demo.entity.Employent;
import com.example.demo.service.Empservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Employee")
public class Employcont {
    @Autowired
    public Empservice es;
    @PostMapping("/create")
    public ResponseEntity<Employent> create(@RequestBody Employent ent){
        return new ResponseEntity<>(es.createemp(ent), HttpStatus.OK);
    }
    @GetMapping("/findallemp")
    public ResponseEntity<List<Employent>> findallemp(){
        return new  ResponseEntity<>(es.findallemp(), HttpStatus.OK);
    }
    @GetMapping("/findbyid{id}")
    public ResponseEntity<Employent> findbyid(@PathVariable long id){
        return new ResponseEntity<>(es.findempbyid(id), HttpStatus.OK);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Employent> update(@PathVariable long id,@RequestBody Employent emp){
        return new ResponseEntity<>(es.updateemp(id,emp),HttpStatus.OK);
    }
    @DeleteMapping("/delete{id}")
    public String delete(@PathVariable long id){
        es.deleteemp(id);
        return "employee "+id+"deleted successfully";
    }

}
