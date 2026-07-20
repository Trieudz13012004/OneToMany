package com.example.oneToMany.DTO;

public class EmployeeDTO {
    private int id;
    private String name;
    private String location;
    private String department;
    private String position;
    private double salary;

    public EmployeeDTO() {}

    public EmployeeDTO(int id, String name, String location, String department, String position, double salary) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.department = department;
        this.position = position;
        this.salary = salary;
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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
