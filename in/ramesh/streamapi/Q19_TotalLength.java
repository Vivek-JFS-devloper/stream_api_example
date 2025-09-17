package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q19 - Calculate total length of all strings in a list
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

public class Q19_TotalLength {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("Java","Stream","API","Example");

        int sum = words.stream().mapToInt(String::length).sum();
        System.out.println(sum);
    }
}
