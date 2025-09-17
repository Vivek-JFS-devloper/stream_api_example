package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q43 - Generate first 10 prime numbers using streams
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

public class Q43_First10Primes {
    public static void main(String[] args) {
        List<Integer> primes = Stream.iterate(2, n -> n + 1)
                .filter(n -> IntStream.range(2, n).allMatch(i -> n % i != 0))
                .limit(10)
                .collect(Collectors.toList());

        System.out.println(primes);
    }
}
