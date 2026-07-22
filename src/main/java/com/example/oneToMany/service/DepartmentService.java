package com.example.oneToMany.service;

import com.example.oneToMany.DTO.CreateDepartmentDTO;
import com.example.oneToMany.DTO.DepartmentDTO;
import com.example.oneToMany.DTO.EmployeeDpDTO;
import com.example.oneToMany.entity.Department;
import com.example.oneToMany.entity.Employee;
import com.example.oneToMany.repository.DepartmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class DepartmentService {
    @Autowired
    protected DepartmentRepo departmentRepo;

    // GET  /department
    public List<DepartmentDTO> getDepartments(){
        List<Department> departments = departmentRepo.findAll();
        List<DepartmentDTO> departmentDTOS = new ArrayList<>();
        for (Department department : departments){
            DepartmentDTO departmentDTO = new DepartmentDTO();
            departmentDTO.setId(department.getId());
            departmentDTO.setName(department.getName());
            departmentDTO.setLocation(department.getLocation());
            List<EmployeeDpDTO> employeeDTOS = new ArrayList<>();
            for( Employee employee : department.getEmployees()){
                EmployeeDpDTO employeeDpDTO = new EmployeeDpDTO();
                employeeDpDTO.setId(employee.getId());
                employeeDpDTO.setName(employee.getName());
                employeeDpDTO.setSalary(employee.getSalary());
                employeeDpDTO.setPosition(employee.getPosition());
                employeeDTOS.add(employeeDpDTO);
            }
            departmentDTO.setEmployees(employeeDTOS);
            departmentDTOS.add(departmentDTO);
        }
        return departmentDTOS;
    }

    // POST  /department
    public Department CreateDepartment(CreateDepartmentDTO dto){
        Department department = new Department();
        department.setName(dto.getName());
        department.setLocation(dto.getLocation());
        departmentRepo.save(department);
        return department;
    }

    // DELETE  /department/{id}
    public Department deleteDepartment(int id){
        Department department = departmentRepo.findById(id).orElseThrow(()-> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "NOT FOUND"
        ));
        departmentRepo.delete(department);
        return department;
    }

    // PUT  /department/{id}
    public void updateDepartment(int id, CreateDepartmentDTO dto){
        Department department = departmentRepo.findById(id).orElseThrow(()-> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "NOT FOUND"
        ));
        department.setName(dto.getName());
        department.setLocation(dto.getLocation());
        departmentRepo.save(department);
    }
}
