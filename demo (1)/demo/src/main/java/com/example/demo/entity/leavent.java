package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;

@Data
@Entity
public class leavent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "From date is required")
    private String fromDate;

    @NotBlank(message = "To date is required")
    private String toDate;

    @NotBlank(message = "Reason is required")
    private String reason;

    private String status;

    @ManyToOne
    private Employent employee;

    @ManyToOne
    private leavetypeent leaveType;
}
