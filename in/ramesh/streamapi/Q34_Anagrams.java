package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q34 - Filter a list of words that are anagrams of a given word
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

public class Q34_Anagrams {
    public static void main(String[] args) {
        String word = "listen";
        List<String> words = Arrays.asList("enlist","google","silent","inlets","banana");

        List<String> anagrams = words.stream()
                .filter(w -> w.length() == word.length() &&
                        w.chars().boxed().sorted().collect(Collectors.toList())
                                .equals(word.chars().boxed().sorted().collect(Collectors.toList())))
                .collect(Collectors.toList());

        System.out.println(anagrams);
    }
}
