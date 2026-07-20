package com.example.oneToMany.service;

import com.example.oneToMany.DTO.EmployeeDTO;
import com.example.oneToMany.entity.Employee;
import com.example.oneToMany.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepo employeeRepo;

    public List<EmployeeDTO> findAll() {
        List<Employee> employees = employeeRepo.findAll();
        List<EmployeeDTO> employeeDTOs = new ArrayList<>();
        for (Employee employee : employees) {
            EmployeeDTO employeeDTO = new EmployeeDTO();
            employeeDTO.setId(employee.getId());
            employeeDTO.setName(employee.getName());
            employeeDTO.setSalary(employee.getSalary());
            employeeDTO.setDepartment(employee.getDepartment().getName());
            employeeDTO.setLocation(employee.getDepartment().getLocation());
            employeeDTO.setPosition(employee.getPosition());
            employeeDTOs.add(employeeDTO);
        }

        return employeeDTOs;
    }
}
