package com.example.oneToMany.DTO;

import com.example.oneToMany.entity.Employee;

import java.util.List;

public class DepartmentDTO {
    private int id;
    private String name;
    private String location;
    private List<EmployeeDTO> employees;

    public DepartmentDTO() {
    }

    public DepartmentDTO(int id, String name, String location, List<EmployeeDTO> employees) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.employees = employees;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public List<EmployeeDTO> getEmployees() {
        return employees;
    }

    public void setEmployees(List<EmployeeDTO> employees) {
        this.employees = employees;
    }
}
