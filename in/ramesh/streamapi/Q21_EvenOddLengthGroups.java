package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q21 - Collect even and odd lengths into maps (TreeMap sorted)
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

import java.util.TreeMap;

public class Q21_EvenOddLengthGroups {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("apple","banana","cat","dog","elephant","fox","java","stream");

        Map<Boolean, TreeMap<Integer, List<String>>> result = words.stream().collect(
                Collectors.partitioningBy(s -> s.length() % 2 == 0,
                        Collectors.groupingBy(String::length, TreeMap::new, Collectors.toList()))
        );

        System.out.println("Even: "); result.get(true).forEach((k,v) -> System.out.println(k + " -> " + v));
        System.out.println("Odd: "); result.get(false).forEach((k,v) -> System.out.println(k + " -> " + v));
    }
}
