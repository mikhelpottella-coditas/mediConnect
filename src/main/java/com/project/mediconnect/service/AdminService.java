package com.project.mediconnect.service;

import com.project.mediconnect.dao.AdminDao;
import com.project.mediconnect.entity.Admin;
import com.project.mediconnect.enums.Roles;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final AdminDao adminDao;
    private final PasswordEncoder passwordEncoder;


    public Admin registerDoctor(Admin admin) {
        admin.getUser().setPassword(passwordEncoder.encode(admin.getUser().getPassword()));
        admin.getUser().setRole(Roles.ADMIN);
        adminDao.save(admin);
        return admin;
    }
}
