package com.example.demo.controllers;

import com.example.demo.entity.leavetypeent;
import com.example.demo.service.leavetypeserv;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Leavetype")
public class leavetpecont {
    @Autowired
    public leavetypeserv es;
    @PostMapping("/create")
    public ResponseEntity<leavetypeent> create(@RequestBody leavetypeent lent){
        return new ResponseEntity<>(es.createleavetype(lent), HttpStatus.OK);
    }
    @GetMapping("/findallleavt")
    public ResponseEntity<List<leavetypeent>> findallemp(){
        return new  ResponseEntity<>(es.findallleavetype(), HttpStatus.OK);
    }
    @GetMapping("/findbyid{id}")
    public ResponseEntity<leavetypeent> findbyid(@PathVariable long id){
        return new ResponseEntity<>(es.findleavetypeById(id), HttpStatus.OK);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<leavetypeent> update(@PathVariable long id, @RequestBody leavetypeent lent){
        return new ResponseEntity<>(es.updateleavetype(id,lent),HttpStatus.OK);
    }
    @DeleteMapping("/delete{id}")
    public String delete(@PathVariable long id){
        es.deleteleavetype(id);
        return "leave "+id+"deleted successfully";
    }

}
