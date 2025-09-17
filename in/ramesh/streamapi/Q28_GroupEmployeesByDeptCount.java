package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q28 - Group employees by department and count
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

public class Q28_GroupEmployeesByDeptCount {
    public static void main(String[] args) {
        List<Employees> employees = Arrays.asList(
            new Employees(101, "A", 1211, "HR", "Noida"),
            new Employees(102, "B", 3302, "HR", "Delhi"),
            new Employees(103, "C", 4500, "IT", "Noida"),
            new Employees(104, "D", 5500, "Finance", "Mumbai"),
            new Employees(105, "E", 7000, "IT", "Pune"),
            new Employees(106, "F", 6500, "Finance", "Delhi"),
            new Employees(107, "G", 8000, "Sales", "Noida"),
            new Employees(108, "H", 9000, "Sales", "Bangalore"),
            new Employees(109, "I", 10000, "IT", "Hyderabad"),
            new Employees(110, "J", 12000, "Finance", "Chennai" )
        );

        Map<String, Long> counts = employees.stream()
                .collect(Collectors.groupingBy(Employees::getDepartment, Collectors.counting()));

        System.out.println(counts);
    }
}

class Employees {
    private int id;
    private String name;
    private int salary;
    private String department;
    private String location;

    public Employees(int id, String name, int salary, String department, String location) {
        this.id = id; this.name = name; this.salary = salary; this.department = department; this.location = location;
    }

    public String getDepartment() { return department; }
}
