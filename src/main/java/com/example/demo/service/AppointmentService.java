package com.example.demo.service;
import com.example.demo.model.Appointment;
import com.example.demo.model.Doctor;
import com.example.demo.model.Patient;
import com.example.demo.repository.AppointmentRepository;
import com.example.demo.repository.DoctorRepository;
import com.example.demo.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@Service

public class AppointmentService {
    @Autowired
    private AppointmentRepository aRepo;
    @Autowired
    private DoctorRepository dRepo;
    @Autowired
    private PatientRepository pRepo;
    public Appointment createAppointment(Appointment appointment){
        Long doctorId = appointment.getDoctor().getDoctorId();
        Long patientId = appointment.getPatient().getPatientId();
        Doctor doctor = dRepo.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        Patient patient = pRepo.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        return aRepo.save(appointment);
    }
    public List<Appointment> getAllAppointments(){
        return aRepo.findAll();
    }

    public Appointment updateAppointment(Long appointmentId, Appointment appointment){
        Appointment ep = aRepo.findById(appointmentId)
                .orElseThrow();
        ep.setAppointmentDate(appointment.getAppointmentDate());
        ep.setDoctor(appointment.getDoctor());
        ep.setPatient(appointment.getPatient());
        return aRepo.save(ep);
    }
    public List<Appointment> getAppointmentsByPatientId(Long patientId) {
        return aRepo.findByPatientPatientId(patientId);
    }

    public List<Appointment> getAppointmentsByDoctorId(Long doctorId) {
        return aRepo.findByDoctorDoctorId(doctorId);
    }
    public void cancelAppointment(Long appointmentId) {
        if(!aRepo.existsById(appointmentId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment Not Found");
        }
        aRepo.deleteById(appointmentId);
        }
    }
