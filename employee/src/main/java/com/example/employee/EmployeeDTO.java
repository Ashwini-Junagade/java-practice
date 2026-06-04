package com.example.employee;
import jakarta.validation.constraints.*;

public class EmployeeDTO {

  
    @Min(value = 1, message = "Id must be greater than 0")
    private int id;

    @NotBlank(message = "Name cannot be empty")
    private String name;

    @Min(value = 1, message = "Salary must be greater than 0")
    private int salary;

    public EmployeeDTO(){}

    public EmployeeDTO(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getSalary() { return salary; }
    public void setSalary(int salary) { this.salary = salary; }
}