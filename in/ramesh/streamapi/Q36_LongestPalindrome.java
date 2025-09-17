package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q36 - Find longest palindrome in a list
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

public class Q36_LongestPalindrome {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("abc","madam","racecar","java");

        String longest = list.stream()
                .filter(s -> s.equals(new StringBuilder(s).reverse().toString()))
                .max(Comparator.comparingInt(String::length))
                .orElse(null);

        System.out.println(longest);
    }
}
