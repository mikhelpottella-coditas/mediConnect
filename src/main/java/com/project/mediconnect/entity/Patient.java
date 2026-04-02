package com.project.mediconnect.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer age;

    @Column(nullable = false)
    private String gender;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private String bloodGroup;

    @Column(nullable = false)
    private String healthProblem;

    @OneToMany(mappedBy = "patient")
    private List<Appointment> appointmentList;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(nullable = false,unique = true)
    private User user;



}
