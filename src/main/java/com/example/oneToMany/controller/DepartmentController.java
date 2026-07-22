package com.example.oneToMany.controller;

import com.example.oneToMany.DTO.CreateDepartmentDTO;
import com.example.oneToMany.DTO.DepartmentDTO;
import com.example.oneToMany.entity.Department;
import com.example.oneToMany.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    //     post
    @PostMapping()
    public ResponseEntity<Department> addDepartment(@Valid @RequestBody CreateDepartmentDTO dto){
        return ResponseEntity.status(201).body(departmentService.CreateDepartment(dto));
    }

    //     delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Department> deleteDepartment(@PathVariable int id ){
        return ResponseEntity.status(200).body(departmentService.deleteDepartment(id));
    }

    //    update department
    @PutMapping("/{id}")
    public ResponseEntity<String> updateDepartment(@PathVariable int id, @Valid @RequestBody CreateDepartmentDTO dto){
        departmentService.updateDepartment(id,dto);
        return ResponseEntity.status(200).body("Department updated successfully");
    }

}
