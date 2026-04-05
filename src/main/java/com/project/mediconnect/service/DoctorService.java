package com.project.mediconnect.service;

import com.project.mediconnect.dao.DoctorDao;
import com.project.mediconnect.dao.PatientDao;
import com.project.mediconnect.entity.Doctor;
import com.project.mediconnect.enums.Roles;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorDao doctorDao;
    private final PasswordEncoder passwordEncoder;

    public Doctor registerDoctor(Doctor doctor) {
        doctor.getUser().setPassword(passwordEncoder.encode(doctor.getUser().getPassword()));
        doctor.getUser().setRole(Roles.DOCTOR);
        doctorDao.save(doctor);
        return doctor;
    }
}
