package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q14 - Find max and min in single pass using streams
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

import java.util.IntSummaryStatistics;

public class Q14_MaxMinSinglePass {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 2, 35, 7, 89, 3, 56);

        IntSummaryStatistics stats = numbers.stream().mapToInt(Integer::intValue).summaryStatistics();

        System.out.println("Max: " + stats.getMax());
        System.out.println("Min: " + stats.getMin());
    }
}
