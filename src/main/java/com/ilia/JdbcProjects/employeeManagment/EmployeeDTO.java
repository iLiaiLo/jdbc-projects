package com.ilia.JdbcProjects.employeeManagment;

public class EmployeeDTO {
    private String firstname;
    private String lastname;
    private double experience;
    private String field;
    private double salary;

    public EmployeeDTO(String firstname, String lastname, double experience, String field, double salary) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.experience = experience;
        this.field = field;
        this.salary = salary;
    }

    public String getFirstName() {
        return firstname;
    }

    public String getLastName() {
        return lastname;
    }

    public double getExperience() {
        return experience;
    }

    public String getField() {
        return field;
    }

    public double getSalary() {
        return salary;
    }
}
