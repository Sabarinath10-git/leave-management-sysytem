package com.example.demo.service;

import com.example.demo.entity.leavetypeent;
import com.example.demo.repository.leavetyperepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class leavetypeserv {
    @Autowired
    public leavetyperepo leavetyperepo;

    //create leave type
    public leavetypeent createleavetype(leavetypeent leavetypeent) {
        return leavetyperepo.save(leavetypeent);
    }

    //findleavetypeall
    public List<leavetypeent> findallleavetype() {
        return leavetyperepo.findAll();
    }

    //findleavebyid
    public leavetypeent findleavetypeById(Long id) {
        return leavetyperepo.findById(id).orElseThrow(() -> new RuntimeException("id not found"));
    }

    //upadate leavetype
    public leavetypeent updateleavetype(Long id, leavetypeent leavetypeent) {
        leavetypeent existleave = leavetyperepo.findById(id).orElseThrow(() -> new RuntimeException("id not found for updtaion"));
        existleave.setName(leavetypeent.getName());
        existleave.setDescription(leavetypeent.getDescription());
        return leavetyperepo.save(existleave);
    }
    //delete leavetype
    public void deleteleavetype(Long id) {
        if (!leavetyperepo.existsById(id)) {
            throw new RuntimeException("id not found");
        }
        leavetyperepo.deleteById(id);
    }

}
