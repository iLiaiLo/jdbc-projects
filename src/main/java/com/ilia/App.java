package com.ilia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

import com.ilia.JdbcProjects.employeeManagment.EmployeeManager;

public class App {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/test-db";
        String username = "database-user";
        String password = "db-user12";
        try (Connection connection = DriverManager.getConnection(url, username, password)) {
            Scanner scanner = new Scanner(System.in);
            int input = -1;
            while (input != 0) {
                System.out.println("please select option");
                System.out.println("1.select all employees");
                System.out.println("2.select employee by criteria");
                System.out.println("3.add employee");
                System.out.println("4.update employee");
                System.out.println("5.delete employee");
                System.out.println("6.sort employees by salary ascending");
                System.out.println("7.sort employees by salary descending");
                System.out.println("8.display users by max salary");
                System.out.println("9.display users by min salary");
                System.out.println("10.display amount of users by field");
                System.out.println("0.exit");
                System.out.println("");

                input = scanner.nextInt();

                EmployeeManager employeeManager = new EmployeeManager(scanner, connection);

                switch (input) {
                    case 1 -> employeeManager.printEmployees();
                    case 2 -> employeeManager.printEmployee();
                    case 3 -> employeeManager.addEmployee();
                    case 4 -> employeeManager.updateEmployee();
                    case 5 -> employeeManager.deleteEmployee();
                    case 6 -> employeeManager.sortEmployeesBySalaryAsc();
                    case 7 -> employeeManager.sortEmployeesBySalaryDesc();
                    case 8 -> employeeManager.getEmployeeWithMaxSalary();
                    case 9 -> employeeManager.getEmployeeWithMinSalary();
                    case 10 -> employeeManager.displayAmountOfUsersByField();
                    case 0 -> System.out.println("exit successfully");
                    default -> System.out.println("invalid input. try again.");
                }
            }

            scanner.close();

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("database error: " + e.getMessage());
        }
    }
}
