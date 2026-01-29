package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Patient;
import com.example.demo.service.PatientService;
import java.util.*;

@RestController
@RequestMapping("/patient")

public class PatientController {

    @Autowired
    private PatientService patientService;

    @PostMapping
    public Patient createPatient(@RequestBody Patient patient) {
        return patientService.createPatient(patient);
    }

    @GetMapping
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }

    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long patientId) {
        return patientService.getPatientById(patientId);
    }

    @PutMapping("/{id}")
    public Patient updatePatient (@PathVariable Long patientId, @RequestBody Patient patient) {
        return patientService.updatePatient (patientId, patient);
    }

    @DeleteMapping("/{id}")
    public void deletePatient(@PathVariable Long patientId) {
        patientService.deletePatient (patientId);
    }
}