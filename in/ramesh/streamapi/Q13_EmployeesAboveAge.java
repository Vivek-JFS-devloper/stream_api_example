package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q13 - From list of Employee find those older than age and map name->age
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

import java.util.stream.Collectors;

record EmployeeRec(String name, int age) {}

public class Q13_EmployeesAboveAge {
    public static void main(String[] args) {
        List<EmployeeRec> employees = Arrays.asList(
                new EmployeeRec("Ramesh", 25),
                new EmployeeRec("Suresh", 32),
                new EmployeeRec("Mahesh", 40),
                new EmployeeRec("Rajesh", 28)
        );

        Map<String, Integer> map = employees.stream()
                .filter(e -> e.age() > 30)
                .collect(Collectors.toMap(EmployeeRec::name, EmployeeRec::age));

        System.out.println(map);
    }
}
