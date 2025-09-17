package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q16 - Filter strings that start with prefix and concatenate them
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

public class Q16_FilterPrefixConcat {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("apple", "apricot", "banana", "app", "orange");

        String joined = words.stream()
                .filter(w -> w.startsWith("app"))
                .collect(Collectors.joining(","));

        System.out.println(joined);
    }
}
