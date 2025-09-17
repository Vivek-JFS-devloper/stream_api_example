package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q27 - Product of all elements in a list
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

public class Q27_ProductOfElements {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,3,4);

        Integer product = nums.stream().reduce(1, (a,b) -> a*b);

        System.out.println(product);
    }
}
