package com.project.mediconnect.controller;

import com.project.mediconnect.entity.Admin;
import com.project.mediconnect.entity.Doctor;
import com.project.mediconnect.entity.Patient;
import com.project.mediconnect.service.AdminService;
import com.project.mediconnect.service.DoctorService;
import com.project.mediconnect.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/register")
@RequiredArgsConstructor
public class RegisterController {

    private final AdminService adminService;
    private final PatientService patientService;
    private final DoctorService doctorService;

    @PostMapping("/doctor")
    public Doctor registerDoctor(@RequestBody Doctor doctor) {
        return doctorService.registerDoctor(doctor);
    }


    @PostMapping("/patient")
    public Patient registerPatient(@RequestBody Patient patient) {
        return patientService.registerDoctor(patient);
    }



    @PostMapping("/admin")
    public Admin registerAdmin(@RequestBody Admin admin) {
        return adminService.registerDoctor(admin);
    }
}
