package com.example.b2ss13.controller;

import com.example.b2ss13.model.Medicine;
import com.example.b2ss13.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicines")
public class MedicineController {

    @Autowired
    private MedicineRepository medicineRepository;

    @GetMapping
    public List<Medicine> list() {
        return medicineRepository.findAll();
    }

    @PostMapping
    public String add(@RequestBody Medicine medicine) {
        medicineRepository.save(medicine);
        return "Thêm thuốc thành công!";
    }
}