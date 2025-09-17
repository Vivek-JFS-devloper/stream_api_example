package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q31 - Sort integers in descending order
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

public class Q31_SortDescending {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(5,2,8,1);

        List<Integer> sorted = nums.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());

        System.out.println(sorted);
    }
}
