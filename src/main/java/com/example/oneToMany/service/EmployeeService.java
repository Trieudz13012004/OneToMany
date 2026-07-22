package com.example.oneToMany.service;

import com.example.oneToMany.DTO.CreateEmployeeDTO;
import com.example.oneToMany.DTO.EmployeeDTO;
import com.example.oneToMany.entity.Department;
import com.example.oneToMany.entity.Employee;
import com.example.oneToMany.repository.DepartmentRepo;
import com.example.oneToMany.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepo employeeRepo;
    @Autowired
    private DepartmentRepo departmentRepo;

    // GET /employee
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

    // Thêm employee cho phòng ban cụ thể
    //  POST  /employee
    // {
    //    "name": "Nguyen Thi Mười",
    //    "position": "FIFA Specialist",
    //    "salary": 1000.0,
    //    "departmentId": 6
    //}
    public void createEmployee(CreateEmployeeDTO dto) {
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setSalary(dto.getSalary());
        employee.setPosition(dto.getPosition());
//         tìm department dựa vào id
        Department department = departmentRepo.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department Not Found"));
        employee.setDepartment(department);
        employeeRepo.save(employee);
    }

    //    delete   DELETE  /employee/{id}
    public void deleteEmployee(int id) {
        employeeRepo.deleteById(id);
    }

    //    update   PUT  /employee/{id}
    public void updateEmployee( int id, CreateEmployeeDTO dto) {
//         tìm employee cần update dựa vào id
        Employee employee = employeeRepo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee Not Found"));
        employee.setName(dto.getName());
        employee.setSalary(dto.getSalary());
        employee.setPosition(employee.getPosition());
//       tìm deprartment ứng với id trong dto
        Department department = departmentRepo.findById(dto.getDepartmentId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department Not Found"));
        employee.setDepartment(department);
        employeeRepo.save(employee);
    }
}
