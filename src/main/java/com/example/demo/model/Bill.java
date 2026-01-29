package com.example.demo.model;
import jakarta.persistence.*;

@Entity
@Table(name = "bill")
public class Bill{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "billid")
    private Long billId;

    @Column(name = "amount", nullable = false)
    private Double amount;

    @Column(name = "status", length = 50, nullable = false)
    private String status;

    @OneToOne
    @JoinColumn(name = "appointmentid", nullable=false, unique = true)
    private Appointment appointment;

    public Bill(){

    }
    public Bill(Double amount, String status, Appointment appointment){
        this.amount = amount;
        this.status = status;
        this.appointment = appointment;
    }

    public Long getBillId() {
        return billId;
    }
    public void setBillId(Long billId) {
        this.billId = billId;
    }

    public Appointment getAppointment() {
        return appointment;
    }
    public void setAppointment(Appointment appointment) {
        this.appointment = appointment;
    }

    public double getAmount() {
        return amount;
    }
    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}