package in.ramesh.streamapi;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

/**
 * Q33 - Toggle 'telco' to 'TELco' using stream
 *
 * Auto-generated example for Stream API demonstration.
 * Author: Ramesh Paswan (prepared for LinkedIn/GitHub share)
 * Generated on: 2025-09-17
 */

public class Q33_ToggleTelco {
    public static void main(String[] args) {
        String str = "telco";

        String res = IntStream.range(0, str.length())
                .mapToObj(i -> i < 3 ? String.valueOf(Character.toUpperCase(str.charAt(i))) : String.valueOf(str.charAt(i)))
                .collect(Collectors.joining());

        System.out.println(res);
    }
}
