package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
@Entity
    @Data
    public class leavetypeent {
        @Id
        @GeneratedValue
        private Long id;
        private String name;
       String description;
    }

