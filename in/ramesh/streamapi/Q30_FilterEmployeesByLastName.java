package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q30 - Filter employees by last name and collect emails
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

record Employee1(String first, String last, String email) {}

public class Q30_FilterEmployeesByLastName {
    public static void main(String[] args) {
        List<Employee1> employees = List.of(
                new Employee1("John","Doe","john@x.com"),
                new Employee1("Jane","Smith","jane@x.com"),
                new Employee1("Jack","Doe","jack@x.com")
        );

        List<String> emails = employees.stream()
                .filter(e -> e.last().equals("Doe"))
                .map(Employee1::email)
                .collect(Collectors.toList());

        System.out.println(emails);
    }
}
