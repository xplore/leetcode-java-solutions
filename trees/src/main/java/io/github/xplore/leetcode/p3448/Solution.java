package io.github.xplore.leetcode.p3448;

import java.util.*;
import java.math.*;

// Approach: Count substrings by their last digit. Digits 1, 2, 5 always divide; 4 and 8 depend only on the last two or
// three digits; 3, 6 and 9 use prefix digit-sum remainders; 7 uses prefix remainders scaled by the inverse of 10 mod 7.
// Counters of earlier prefixes make every digit O(1).
// Time: O(n), Space: O(1)
public class Solution {
    public long countSubstrings(String s) {
        int length = s.length();
        long total = 0;
        int[] sumModThreeCount = new int[3];
        int[] sumModNineCount = new int[9];
        int[] keyModSevenCount = new int[7];
        int sumModThree = 0;
        int sumModNine = 0;
        int prefixModSeven = 0;
        int inverseTenPowerModSeven = 1;
        int previousDigit = 0;
        int secondPreviousDigit = 0;

        for (int position = 0; position < length; position++) {
            // Register the prefix that ends just before this position as a possible substring start.
            sumModThreeCount[sumModThree]++;
            sumModNineCount[sumModNine]++;
            keyModSevenCount[prefixModSeven * inverseTenPowerModSeven % 7]++;

            // Update the running prefix values to include this digit.
            int digit = s.charAt(position) - '0';
            sumModThree = (sumModThree + digit) % 3;
            sumModNine = (sumModNine + digit) % 9;
            prefixModSeven = (prefixModSeven * 10 + digit) % 7;
            inverseTenPowerModSeven = inverseTenPowerModSeven * 5 % 7;

            // Count substrings ending here that are divisible by this digit.
            switch (digit) {
                case 1:
                case 2:
                case 5:
                    // Divisibility depends only on the last digit, so every start works.
                    total += position + 1;
                    break;
                case 3:
                case 6:
                    // Digit sum must be a multiple of 3 (and the last digit 6 is already even).
                    total += sumModThreeCount[sumModThree];
                    break;
                case 4:
                    // Single digit, plus any longer substring whose last two digits form a multiple of 4.
                    total += 1;
                    if (position >= 1 && (previousDigit * 10 + 4) % 4 == 0) {
                        total += position;
                    }
                    break;
                case 7:
                    // Matching scaled prefix remainders mean the substring value is a multiple of 7.
                    total += keyModSevenCount[prefixModSeven * inverseTenPowerModSeven % 7];
                    break;
                case 8:
                    // Single digit, two-digit substring, and longer ones decided by their last three digits.
                    total += 1;
                    if (position >= 1 && (previousDigit * 10 + 8) % 8 == 0) {
                        total += 1;
                    }
                    if (position >= 2 && (secondPreviousDigit * 100 + previousDigit * 10 + 8) % 8 == 0) {
                        total += position - 1;
                    }
                    break;
                case 9:
                    total += sumModNineCount[sumModNine];
                    break;
                default:
                    // Digit 0 never divides anything.
                    break;
            }
            secondPreviousDigit = previousDigit;
            previousDigit = digit;
        }
        return total;
    }
}
