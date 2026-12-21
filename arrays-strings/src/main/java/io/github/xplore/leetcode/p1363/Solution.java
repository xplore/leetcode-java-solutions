package io.github.xplore.leetcode.p1363;

import java.util.*;
import java.math.*;

// Approach: sort digits descending for the largest number; fix the remainder mod 3 by removing one digit with the same remainder, or else two digits with the other remainder (smallest first).
// Time: O(n), Space: O(1).
public class Solution {
    public String largestMultipleOfThree(int[] digits) {
        // Count of each digit.
        int[] cnt = new int[10];
        int sum = 0;
        for (int digit : digits) {
            cnt[digit]++;
            sum += digit;
        }
        // Remainder of the digit sum modulo 3.
        int rem = sum % 3;
        if (rem != 0) {
            // Digits grouped by remainder: same = remainder rem, other = the opposite.
            int[] same = rem == 1 ? new int[]{1, 4, 7} : new int[]{2, 5, 8};
            int[] other = rem == 1 ? new int[]{2, 5, 8} : new int[]{1, 4, 7};
            boolean done = false;
            // Prefer removing one digit with the same remainder.
            for (int distance : same) {
                if (cnt[distance] > 0) {
                    cnt[distance]--;
                    done = true;
                    break;
                }
            }
            if (!done) {
                // Else remove two digits with the other remainder.
                int need = 2;
                for (int distance : other) {
                    while (need > 0 && cnt[distance] > 0) {
                        cnt[distance]--;
                        need--;
                    }
                }
                if (need > 0) return "";
            }
        }
        // Build the answer from the largest digit to the smallest.
        StringBuilder builder = new StringBuilder();
        for (int direction = 9; direction >= 0; direction--) {
            for (int columnIndex = cnt[direction]; columnIndex > 0; columnIndex--) builder.append((char) ('0' + direction));
        }
        if (builder.length() == 0) return "";
        // Only zeros: avoid leading zeros.
        if (builder.charAt(0) == '0') return "0";
        return builder.toString();
    }
}
