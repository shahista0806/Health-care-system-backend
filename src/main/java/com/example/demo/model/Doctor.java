package com.example.demo.model;
import jakarta.persistence.*;

@Entity
@Table(name = "doctor")
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "doctorid")
    private Long doctorId;
    @Column(name = "doctorname", nullable = false, length =100)
    private String doctorName;
    @Column(name = "specialization", nullable = false, length =100)
    private String specialization;

    @Column(name = "experience", nullable = false)
    private Integer experience;

    public Doctor(){

    }
    public Doctor(String doctorName, String specialization, Integer experience){
        this.doctorName = doctorName;
        this.specialization = specialization;
        this.experience = experience;
    }
    public Long getDoctorId() {
        return doctorId;
    }
    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public String getDoctorName() {
        return doctorName;
    }
    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public Integer getExperience() {
        return experience;
    }

    public void setExperience(Integer experience) {
        this.experience = experience;
    }
}