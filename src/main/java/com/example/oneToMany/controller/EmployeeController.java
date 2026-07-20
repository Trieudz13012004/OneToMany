package com.example.oneToMany.controller;

import com.example.oneToMany.DTO.EmployeeDTO;
import com.example.oneToMany.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @GetMapping()
    public List<EmployeeDTO> findAll() {
        return employeeService.findAll();
    }
}
