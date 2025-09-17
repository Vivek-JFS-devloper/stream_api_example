package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q2 - Convert list of integers into map (num -> square)
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

import java.util.function.Function;
import java.util.stream.Collectors;

public class Q2_ListToMapSquare {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6);

        Map<Integer,Integer> map = list.stream()
                .collect(Collectors.toMap(Function.identity(), n -> n*n));

        System.out.println(map);
    }
}
