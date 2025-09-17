package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q4 - Merge two lists, remove duplicates, and find average
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

import java.util.stream.Collectors;

public class Q4_MergeAndAverage {
    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(1,2,3,4,5);
        List<Integer> list2 = Arrays.asList(4,5,6,7,8);

        double average = Stream.concat(list1.stream(), list2.stream())
                .distinct()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);

        System.out.println(average);
    }
}
