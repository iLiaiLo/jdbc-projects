package com.ilia.JdbcProjects.employeeManagment;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PrintResult {
    protected static void printAll(ResultSet resultSet) throws SQLException {

        while (resultSet.next()) {
            String id = resultSet.getString("id");
            String firstname = resultSet.getString("firstname");
            String lastname = resultSet.getString("lastname");
            double experience = resultSet.getDouble("experience");
            String field = resultSet.getString("field");
            double salary = resultSet.getDouble("salary");
            String fmt = (experience == 1) ? " year" : " years";
            String resultStr = "id: " + id + "\nfirstname: " + firstname + "\nlastname: " + lastname +
                    "\nexperience: " + experience + fmt + " \nfield: " + field + "\nsalary: " + salary +
                    " $";
            System.out.println(resultStr);
            System.out.println("--------------");

        }

        System.out.println("===========================================================");

    }

    protected static void printAll(int arg) {
        System.out.println("success: " + arg);
        System.out.println("===========================================================");
    }

    protected static void printFrequency(ResultSet resultSet) throws SQLException {
        while (resultSet.next()) {
            String field = resultSet.getString("field");
            int count = resultSet.getInt("count");

            String resultString = "field: " + field + " count: " + count;
            System.out.println(resultString);
            System.out.println("--------------");
        }
        System.out.println("===========================================================");
    }
}
