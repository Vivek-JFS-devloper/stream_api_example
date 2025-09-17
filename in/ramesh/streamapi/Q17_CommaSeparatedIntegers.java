package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q17 - Create comma separated string from integers list
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

public class Q17_CommaSeparatedIntegers {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10,20,30,40,50);

        String csv = numbers.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));

        System.out.println(csv);
    }
}
