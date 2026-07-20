package com.example.oneToMany.controller;

import com.example.oneToMany.DTO.DepartmentDTO;
import com.example.oneToMany.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    @GetMapping()
    public List<DepartmentDTO> getAllDepartment() {
        return departmentService.getDepartments();
    }
}
