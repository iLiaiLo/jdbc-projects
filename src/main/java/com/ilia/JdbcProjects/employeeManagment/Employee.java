package com.ilia.JdbcProjects.employeeManagment;

import java.util.UUID;

public class Employee {
    private UUID id;
    private String firstname;
    private String lastname;
    private double experience;
    private String field;
    private double salary;

    public Employee(UUID id, String firstname, String lastname, double experience, String field, double salary) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.experience = experience;
        this.field = field;
        this.salary = salary;
    }

    public UUID getId() {
        return id;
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
