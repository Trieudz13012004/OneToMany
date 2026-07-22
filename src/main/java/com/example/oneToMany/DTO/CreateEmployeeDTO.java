package com.example.oneToMany.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CreateEmployeeDTO {
    @NotNull(message = "Lương không được để trống")
    @Positive(message = "Lương phải lớn hơn 0")
    private double salary;
    @NotBlank(message = "Vị trí không được để trống")
    private String position;
    @NotBlank(message = "Tên không được để trống")
    private String name;
    @NotNull(message = "departmentId không được để trống")
    @Positive(message = "departmentId phải lớn hơn 0")
    private int departmentId;

    public CreateEmployeeDTO() {
    }

    public CreateEmployeeDTO(String name, String position, double salary, int departmentId) {
        this.name = name;
        this.position = position;
        this.salary = salary;
        this.departmentId = departmentId;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}
