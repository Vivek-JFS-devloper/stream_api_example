package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q7 - Find the longest string in a list
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

import java.util.Comparator;

public class Q7_LongestString {
    public static void main(String[] args) {
        List<String> strings = Arrays.asList("apple", "banana", "cherry", "watermelon", "kiwi");

        String longest = strings.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse(null);

        System.out.println(longest);
    }
}
