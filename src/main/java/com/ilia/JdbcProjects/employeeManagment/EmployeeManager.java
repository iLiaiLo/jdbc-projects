package com.ilia.JdbcProjects.employeeManagment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Scanner;
import java.util.UUID;

public class EmployeeManager {
    private Scanner scanner;
    private Connection connection;

    public EmployeeManager(Scanner scanner, Connection connection) {
        this.connection = connection;
        this.scanner = scanner;
    }

    public void printEmployees() throws SQLException {
        String query = "SELECT * FROM employees";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        ResultSet resultSet = preparedStatement.executeQuery();
        PrintResult.printAll(resultSet);
    }

    public void printEmployee() throws SQLException {
        System.out.println("enter criteria 1:id 2:firstname 3:lastname");
        int criteria = scanner.nextInt();
        scanner.nextLine();
        String criteriaString = Utils.getCriteriaString(criteria);

        if (criteriaString.length() == 0) {
            return;
        }

        System.out.println("enter input value");
        String inputStr = scanner.nextLine();

        String query = "SELECT * FROM employees WHERE " + criteriaString + " = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setString(1, inputStr);

        ResultSet resultSet = preparedStatement.executeQuery();

        PrintResult.printAll(resultSet);

    }

    public void addEmployee() throws SQLException {

        String query = "INSERT INTO employees (id,firstname,lastname,experience,field,salary) VALUES(?,?,?,?,?,?)";
        PreparedStatement preparedStatement = connection.prepareStatement(query);

        Employee employee = Utils.newEmployee(scanner);

        preparedStatement.setObject(1, employee.getId(), Types.OTHER);
        preparedStatement.setString(2, employee.getFirstName());
        preparedStatement.setString(3, employee.getLastName());
        preparedStatement.setDouble(4, employee.getExperience());
        preparedStatement.setString(5, employee.getField());
        preparedStatement.setDouble(6, employee.getSalary());

        int rowsInserted = preparedStatement.executeUpdate();
        System.out.println("sucessfully added to database");

        PrintResult.printAll(rowsInserted);

    }

    public void updateEmployee() throws SQLException {

        String query = "UPDATE employees SET firstname=?, lastname=?,experience=?, field=?, salary=? WHERE id=?";
        PreparedStatement preparedStatement = connection.prepareStatement(query);

        EmployeeDTO employee = Utils.updateExistingEmployeeData(scanner);

        System.out.println("enter id of Employee");
        scanner.nextLine();
        String id = scanner.nextLine();

        UUID UUid = UUID.fromString(id);

        preparedStatement.setObject(6, UUid, Types.OTHER);

        preparedStatement.setString(1, employee.getFirstName());
        preparedStatement.setString(2, employee.getLastName());
        preparedStatement.setDouble(3, employee.getExperience());
        preparedStatement.setString(4, employee.getField());
        preparedStatement.setDouble(5, employee.getSalary());

        int rowsInserted = preparedStatement.executeUpdate();

        PrintResult.printAll(rowsInserted);

    }

    public void deleteEmployee() throws SQLException {

        System.out.println("enter Employee id to delete");
        scanner.nextLine();

        String id = scanner.nextLine();
        UUID UUid = UUID.fromString(id);

        String query = "DELETE FROM employees WHERE id=?";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setObject(1, UUid, Types.OTHER);

        int rowsInserted = preparedStatement.executeUpdate();
        PrintResult.printAll(rowsInserted);

    }

    public void sortEmployeesBySalaryAsc() throws SQLException {
        String query = "SELECT * FROM employees ORDER BY salary";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        ResultSet resultSet = preparedStatement.executeQuery();

        PrintResult.printAll(resultSet);

    }

    public void sortEmployeesBySalaryDesc() throws SQLException {
        String query = "SELECT * FROM employees ORDER BY salary DESC";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        ResultSet resultSet = preparedStatement.executeQuery();

        PrintResult.printAll(resultSet);

    }

    public void getEmployeeWithMaxSalary() throws SQLException {
        String query = "SELECT * FROM employees WHERE salary = (SELECT MAX(salary) FROM employees)";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        ResultSet resultSet = preparedStatement.executeQuery();
        PrintResult.printAll(resultSet);

    }

    public void getEmployeeWithMinSalary() throws SQLException {
        String query = "SELECT * FROM employees WHERE salary = (SELECT MIN(salary) FROM employees)";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        ResultSet resultSet = preparedStatement.executeQuery();
        PrintResult.printAll(resultSet);
    }

    public void displayAmountOfUsersByField() throws SQLException {
        String query = "SELECT field , COUNT(field) FROM employees GROUP BY field";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        ResultSet resultSet = preparedStatement.executeQuery();
        PrintResult.printFrequency(resultSet);
    }
}
