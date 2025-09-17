package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q11 - Convert list of strings to map (string->length)
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

import java.util.function.Function;
import java.util.stream.Collectors;

public class Q11_StringToLengthMap {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("apple", "banana", "kiwi", "mango", "grape");

        Map<String, Integer> map = words.stream()
                .collect(Collectors.toMap(Function.identity(), String::length, (a,b) -> a, TreeMap::new));

        map.forEach((k,v) -> System.out.println(k + " : " + v));
    }
}
