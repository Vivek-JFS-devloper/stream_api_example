package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q32 - Get count, min, max, sum, average using Stream API
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

import java.util.IntSummaryStatistics;

public class Q32_SummaryStats {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,3,4,5);

        IntSummaryStatistics stats = nums.stream().mapToInt(i -> i).summaryStatistics();
        System.out.println(stats);
    }
}
