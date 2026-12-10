package com.example.demo.repository;

import com.example.demo.entity.leavent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
    public  interface leaverepo extends JpaRepository<leavent,Long>{
    List<leavent> findByEmployee_Id(Long id);
}
