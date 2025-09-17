package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q1 - Filter a list of strings by substring and sort reverse
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

import java.util.Comparator;
import java.util.stream.Collectors;

public class Q1_FilterAndSort {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("apple", "banana", "apricot", "grape", "pineapple", "mango");
        String substring = "app";

        // Approach: filter -> sort reverse -> collect
        List<String> result = list.stream()
                .filter(s -> s.contains(substring))
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        System.out.println(result);
    }
}
