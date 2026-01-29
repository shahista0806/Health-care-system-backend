package com.example.demo.repository;

import com.example.demo.model.Appointment;
import com.example.demo.model.Patient;
import com.example.demo.model.Doctor;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AppointmentRepository extends JpaRepository <Appointment, Long> {
    List<Appointment> findByPatientPatientId(Long patientId);
    List<Appointment> findByDoctorDoctorId(Long doctorId);
}