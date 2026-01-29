package com.example.demo.service;
import com.example.demo.repository.BillRepository;
import com.example.demo.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.model.Bill;
import com.example.demo.model.Appointment;
import java.util.*;

@Service
public class BillService {
    @Autowired
    private BillRepository bRepo;
    @Autowired
    private AppointmentRepository aRepo;

    public Bill generateBill(Bill bill) {
        Long appointmentId = bill.getAppointment().getAppointmentId();

        Appointment appointment = aRepo.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
        bill.setAppointment(appointment);
        return bRepo.save(bill);
    }

    public List<Bill> getAllBills() {
        return bRepo.findAll();
    }

//    public Bill getBillById(Long billId) {
//        return bRepo.findById(billId)
//                .orElseThrow();
//    }

    public Bill updateBill(Long billId, Bill bill) {
        Bill bb = bRepo.findById(billId).orElseThrow();
        bb.setAmount(bill.getAmount());
        bb.setStatus(bill.getStatus());
        bb.setAppointment(bill.getAppointment());
        return bRepo.save(bb);
    }
}