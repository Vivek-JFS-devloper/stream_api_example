package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q15 - Sort employees first by age then name
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

import java.util.Comparator;

record Emp(String name, int age) {}

public class Q15_SortEmployeesAgeThenName {
    public static void main(String[] args) {
        List<Emp> employees = Arrays.asList(
                new Emp("Ramesh", 28),
                new Emp("Suresh", 25),
                new Emp("Amit", 25),
                new Emp("Vikas", 30),
                new Emp("Ajay", 28)
        );

        List<Emp> sorted = employees.stream()
                .sorted(Comparator.comparingInt(Emp::age).thenComparing(Emp::name))
                .collect(Collectors.toList());

        sorted.forEach(System.out::println);
    }
}
