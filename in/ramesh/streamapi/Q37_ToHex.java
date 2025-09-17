package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q37 - Convert integers to hexadecimal strings
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

public class Q37_ToHex {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(110, 15, 255);

        List<String> hex = nums.stream().map(Integer::toHexString).collect(Collectors.toList());
        System.out.println(hex);
    }
}
