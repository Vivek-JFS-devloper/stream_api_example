package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q29 - Group list by length (TreeMap) and then sort alphabetically inside lists
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

import java.util.TreeMap;

public class Q29_GroupByLengthThenAlpha {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("java","go","spring","ai");

        TreeMap<Integer, List<String>> grouped = list.stream()
                .collect(Collectors.groupingBy(String::length, TreeMap::new, Collectors.collectingAndThen(
                        Collectors.toList(), l -> { l.sort(Comparator.naturalOrder()); return l; }
                )));

        System.out.println(grouped);
    }
}
