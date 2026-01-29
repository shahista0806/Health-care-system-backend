package com.example.demo.controller;

import com.example.demo.service.BillService;
import com.example.demo.model.Bill;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/bill")
public class BillController {

    @Autowired
    private BillService billService;

    @PostMapping
    public Bill generateBill(@RequestBody Bill bill) {
        return billService.generateBill(bill);
    }

//    @GetMapping("")
//    public List<Bill> getBillByPatientId(@PathVariable Long patientId) {
//        return billService.getBillByPatientId(patientId);
//    }
    @GetMapping
    public List<Bill> getAllBills(){
        return billService.getAllBills();
    }

    @PutMapping("/{billId}")
    public Bill updateBill(@PathVariable Long billId, @RequestBody Bill bill){
        return billService.updateBill(billId, bill);
    }
}