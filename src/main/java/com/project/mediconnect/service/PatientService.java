package com.project.mediconnect.service;

import com.project.mediconnect.dao.PatientDao;
import com.project.mediconnect.entity.Patient;
import com.project.mediconnect.enums.Roles;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientDao patientDao;
    private final PasswordEncoder passwordEncoder;


    public Patient registerDoctor(Patient patient) {
        patient.getUser().setPassword(passwordEncoder.encode(patient.getUser().getPassword()));
        patient.getUser().setRole(Roles.PATIENT);
        patientDao.save(patient);
        return patient;
    }
}
