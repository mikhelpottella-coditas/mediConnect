package com.project.mediconnect.service;

import com.project.mediconnect.dao.AppointmentDao;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppoinmentService {

    private final AppointmentDao appointmentDao;



}
