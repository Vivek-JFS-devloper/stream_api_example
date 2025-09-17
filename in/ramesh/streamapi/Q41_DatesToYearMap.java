package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q41 - Convert list of LocalDate to map year->list of dates
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

public class Q41_DatesToYearMap {
    public static void main(String[] args) {
        List<LocalDate> dateList = Arrays.asList(LocalDate.of(2023,5,20), LocalDate.of(2023,8,10), LocalDate.of(2024,1,15));

        Map<Integer, List<LocalDate>> map = dateList.stream()
                .collect(Collectors.groupingBy(LocalDate::getYear));

        System.out.println(map);
    }
}
