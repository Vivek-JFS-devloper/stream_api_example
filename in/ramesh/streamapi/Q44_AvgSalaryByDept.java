package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q44 - Average salary by department
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

public class Q44_AvgSalaryByDept {
    public static void main(String[] args) {
        List<Emp> emps = Arrays.asList(new Emp("IT", 50000), new Emp("IT", 60000), new Emp("HR", 40000),
                new Emp("HR", 45000), new Emp("Finance", 70000));

        Map<String, Double> collect = emps.stream()
                .collect(Collectors.groupingBy(Emp::dept, Collectors.averagingDouble(Emp::salary)));
        System.out.println(collect);
    }
}

record Emp(String dept, double salary) {}
