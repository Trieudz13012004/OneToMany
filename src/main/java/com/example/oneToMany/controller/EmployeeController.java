package com.example.oneToMany.controller;

import com.example.oneToMany.DTO.CreateEmployeeDTO;
import com.example.oneToMany.DTO.EmployeeDTO;
import com.example.oneToMany.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    //    get
    @GetMapping()
    public List<EmployeeDTO> findAll() {
        return employeeService.findAll();
    }

    //    post
    @PostMapping()
    public ResponseEntity<String> createEmployee(@Valid @RequestBody CreateEmployeeDTO dto) {
        employeeService.createEmployee(dto);
        return ResponseEntity.ok().body("Employee created successfully");
    }

    //    delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable int id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok().body("deleted successfully");
    }

    //    update
    @PutMapping("/{id}")
    public String updateEmployee(@PathVariable int id, @Valid @RequestBody CreateEmployeeDTO dto) {
        employeeService.updateEmployee(id, dto);
        return "Employee updated successfully";
    }

}
