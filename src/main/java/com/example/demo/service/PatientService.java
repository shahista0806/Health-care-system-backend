package com.example.demo.service;
import com.example.demo.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import com.example.demo.model.Patient;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
@Service

public class PatientService {

    @Autowired
    private PatientRepository pRepo;
    public Patient createPatient (Patient patient) {
        return pRepo.save(patient);
    }
    public List<Patient> getAllPatients() {
    return pRepo.findAll();
    }
    public Patient getPatientById(Long patientId) {
        return pRepo.findById(patientId).orElseThrow();
    }
    public Patient updatePatient (Long patientId, Patient patient) {
        Patient pp = pRepo.findById(patientId)
                .orElseThrow();
        pp.setPatientName(patient.getPatientName());
        pp.setAge(patient.getAge());
        pp.setGender(patient.getGender());
        pp.setMedicalHistory(patient.getMedicalHistory());
        return pRepo.save(pp);
    }
    public void deletePatient(Long patientId){
        if(!pRepo.existsById(patientId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient Not Found");
        }
            pRepo.deleteById(patientId);
        }
    }

