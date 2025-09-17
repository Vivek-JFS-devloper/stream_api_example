package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q38 - Find unique substrings of length k in a string
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

public class Q38_UniqueSubstrings {
    public static void main(String[] args) {
        String s = "banana";
        int k = 3;

        List<String> subs = IntStream.range(0, s.length()-k+1)
                .mapToObj(i -> s.substring(i, i+k))
                .distinct()
                .collect(Collectors.toList());

        System.out.println(subs);
    }
}
