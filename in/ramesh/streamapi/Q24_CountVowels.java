package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q24 - Count vowels in a string
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

public class Q24_CountVowels {
    public static void main(String[] args) {
        String str = "helliio world";

        long count = str.toLowerCase().chars()
                .filter(c -> "aeiou".indexOf(c) != -1)
                .count();

        System.out.println(count);
    }
}
