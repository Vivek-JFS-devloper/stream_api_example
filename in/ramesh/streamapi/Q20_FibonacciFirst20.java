package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q20 - Generate first 20 Fibonacci numbers using streams
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

public class Q20_FibonacciFirst20 {
    public static void main(String[] args) {
        List<Integer> fib = Stream.iterate(new int[]{0,1}, f -> new int[]{f[1], f[0]+f[1]})
                .limit(20)
                .map(f -> f[0])
                .collect(Collectors.toList());

        System.out.println(fib);
    }
}
