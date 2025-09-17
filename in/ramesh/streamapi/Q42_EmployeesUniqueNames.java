package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q42 - From list of employees collect those with unique names
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

record EmployeeUnique(String name) {}

public class Q42_EmployeesUniqueNames {
    public static void main(String[] args) {
        List<EmployeeUnique> employees = Arrays.asList(new EmployeeUnique("Alice"), new EmployeeUnique("Bob"), new EmployeeUnique("Alice"), new EmployeeUnique("Charlie"));

        employees.stream()
                .collect(Collectors.groupingBy(EmployeeUnique::name))
                .entrySet().stream()
                .filter(e -> e.getValue().size() == 1)
                .map(Map.Entry::getKey)
                .forEach(System.out::println);
    }
}
