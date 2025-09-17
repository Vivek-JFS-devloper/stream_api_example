package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q18 - Filter strings with even lengths and convert to uppercase
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

public class Q18_EvenLengthUppercase {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("java","stream","api","filter","map","collect");

        List<String> result = words.stream()
                .filter(s -> s.length() % 2 == 0)
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println(result);
    }
}
