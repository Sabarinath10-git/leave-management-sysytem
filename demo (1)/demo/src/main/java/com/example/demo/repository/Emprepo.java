package com.example.demo.repository;

import com.example.demo.entity.Employent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Emprepo extends JpaRepository<Employent,Long> {
}
