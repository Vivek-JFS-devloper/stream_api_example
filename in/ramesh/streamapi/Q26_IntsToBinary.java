package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q26 - Convert integers to binary string representations
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

public class Q26_IntsToBinary {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(2,4,8);

        List<String> binaries = nums.stream().map(Integer::toBinaryString).collect(Collectors.toList());

        System.out.println(binaries);
    }
}
