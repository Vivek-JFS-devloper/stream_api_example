package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q12 - Sum of primes in a list
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

public class Q12_SumOfPrimes {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 3, 5, 8, 11, 15, 17, 20);

        int sum = numbers.stream()
                .filter(n -> n > 1 && IntStream.rangeClosed(2, (int)Math.sqrt(n)).allMatch(i -> n % i != 0))
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println(sum);
    }
}
