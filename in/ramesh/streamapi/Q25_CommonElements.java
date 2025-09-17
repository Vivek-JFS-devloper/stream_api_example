package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q25 - Find common elements between two lists
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

public class Q25_CommonElements {
    public static void main(String[] args) {
        List<String> l1 = Arrays.asList("a","b","c","d");
        List<String> l2 = Arrays.asList("c","d","e","f");

        List<String> common = l1.stream().filter(l2::contains).collect(Collectors.toList());

        System.out.println(common);
    }
}
