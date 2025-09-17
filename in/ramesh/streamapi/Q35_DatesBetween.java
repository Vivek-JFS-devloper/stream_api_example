package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q35 - Generate list of dates between two dates using LocalDate.datesUntil
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

public class Q35_DatesBetween {
    public static void main(String[] args) {
        LocalDate start = LocalDate.of(2025,1,1);
        LocalDate end = LocalDate.of(2025,1,5);

        List<LocalDate> list = start.datesUntil(end.plusDays(1)).collect(Collectors.toList());
        System.out.println(list);
    }
}
