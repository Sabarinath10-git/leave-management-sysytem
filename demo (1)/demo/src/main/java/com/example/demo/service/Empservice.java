package com.example.demo.service;
import com.example.demo.entity.Employent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.repository.Emprepo;

import java.util.List;

@Service
public class Empservice {
    @Autowired
    private Emprepo emprepo;
    //create
public Employent createemp(Employent emp){
    return emprepo.save(emp);
}
//findall
public List<Employent> findallemp(){
    return emprepo.findAll();
}
//finbid
public Employent findempbyid(Long id){
    return emprepo.findById(id).orElseThrow(()->new RuntimeException("Not found"));
}
//upd
public Employent updateemp(Long id,Employent emp){
    Employent empexist=emprepo.findById(id).orElseThrow(()-> new RuntimeException("Not found"));

    empexist.setName(emp.getName());
    empexist.setEmail(emp.getEmail());
    empexist.setDepartment(emp.getDepartment());
    return emprepo.save(empexist);
}
//del
public void deleteemp(Long id){
    if (!emprepo.existsById(id)) {
        throw new RuntimeException("Employee not found");
    }

    emprepo.deleteById(id);
}
}
