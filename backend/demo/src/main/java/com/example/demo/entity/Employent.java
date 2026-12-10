package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import lombok.Data;

@Entity
@Data
public class Employent {

        @Id
        @GeneratedValue
        private Long id;
        private String name;
        @Email
        private String email;
        private String department;
}
