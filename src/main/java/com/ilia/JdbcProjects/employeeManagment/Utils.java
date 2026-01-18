package com.ilia.JdbcProjects.employeeManagment;

import java.util.Scanner;
import java.util.UUID;

public class Utils {
    protected static String getCriteriaString(int criteria) {
        String criteriaString = "";
        switch (criteria) {
            case 1 -> criteriaString = "id";
            case 2 -> criteriaString = "firstname";
            case 3 -> criteriaString = "lastname";
            default -> System.out.println("error: criteria should be number between 1 to 3!");
        }
        return criteriaString;
    }

    protected static Employee newEmployee(Scanner scanner) {

        UUID id = UUID.randomUUID();

        scanner.nextLine();

        System.out.println("enter firstname:");

        String firstname = scanner.nextLine();

        System.out.println("enter lastname:");
        String lastname = scanner.nextLine();

        System.out.println("enter experience (years)");
        double experience = scanner.nextDouble();

        scanner.nextLine();

        System.out.println("enter field");
        String field = scanner.nextLine();

        System.out.println("enter salary");
        double salary = scanner.nextDouble();

        Employee newEmployee = new Employee(id, firstname, lastname, experience, field, salary);

        return newEmployee;
    }

    protected static EmployeeDTO updateExistingEmployeeData(Scanner scanner) {
        scanner.nextLine();

        System.out.println("enter firstname");
        String firstname = scanner.nextLine();

        System.out.println("enter lastname");
        String lastname = scanner.nextLine();

        System.out.println("enter experience");
        double experience = scanner.nextDouble();

        scanner.nextLine();

        System.out.println("enter field");
        String field = scanner.nextLine();

        System.out.println("enter salary");
        double salary = scanner.nextDouble();

        return new EmployeeDTO(firstname, lastname, experience, field, salary);
    }
}
