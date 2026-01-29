package com.example.demo.service;
import com.example.demo.model.Doctor;
import com.example.demo.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@Service
public class DoctorService {
    @Autowired
    private DoctorRepository dRepo;

    public Doctor createDoctor(Doctor doctor) {
        return dRepo.save(doctor);
    }

    public List<Doctor> getAllDoctors() {
        return dRepo.findAll();
    }

    public Doctor getDoctorById(Long doctorId) {
        return dRepo.findById(doctorId)
                .orElseThrow();
    }

    public Doctor updateDoctor(Long doctorId, Doctor doctor) {
        Doctor dd = dRepo.findById(doctorId)
                .orElseThrow();
        dd.setDoctorName(doctor.getDoctorName());
        dd.setSpecialization(doctor.getSpecialization());
        dd.setExperience(doctor.getExperience());
        return dRepo.save(dd);
    }

    public void deleteDoctor(Long doctorId) {
        if (!dRepo.existsById(doctorId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor Not Found");
        }
        dRepo.deleteById(doctorId);
    }

    public List<Doctor> getDoctorsBySpecialization(String spec) {
        List<Doctor> dlist = dRepo.findBySpecialization(spec);
        if (dlist.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctors Not Found");
        }
        return dlist;
    }
}