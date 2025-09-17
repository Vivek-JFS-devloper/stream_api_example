package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q23 - Remove elements that appear more than once (keep only unique elements)
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

import java.util.Collections;

public class Q23_RemoveDuplicatesKeepUnique {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,2,3,4,4,5);

        List<Integer> unique = nums.stream()
                .filter(n -> Collections.frequency(nums, n) == 1)
                .collect(Collectors.toList());

        System.out.println(unique);
    }
}
