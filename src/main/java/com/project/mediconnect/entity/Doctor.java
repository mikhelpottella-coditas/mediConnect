package com.project.mediconnect.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class Doctor {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private Double experience;
    @Column(nullable = false)
    private String specialization;
    @Column(nullable = false)
    private String email;


    @ManyToOne
    @JoinColumn(nullable = false, name = "department_id", referencedColumnName = "id")
    private Department department;


    @OneToMany(mappedBy = "doctor")
    private List<Appointment> appointmentList;


    @OneToOne(cascade = CascadeType.ALL)
    private User user;


}
