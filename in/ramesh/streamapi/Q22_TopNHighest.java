package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q22 - Find top N highest unique values in a list
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

import java.util.Comparator;

public class Q22_TopNHighest {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10,50,20,90,70,30,80,40,60);
        int N = 3;

        List<Integer> topN = numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .limit(N)
                .collect(Collectors.toList());

        System.out.println(topN);
    }
}
