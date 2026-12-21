package io.github.xplore.leetcode.p0166;

import java.util.*;
import java.math.*;

// Approach: long division; remember the position in the output where each remainder first occurred.
// When a remainder repeats, the digits since then repeat, so wrap them in parentheses.
// Time: O(denominator), Space: O(denominator).
import java.util.*;
public class Solution {
    public String fractionToDecimal(int numerator, int denominator) {
        if (numerator == 0) return "0";
        StringBuilder result = new StringBuilder();
        // Negative result when exactly one operand is negative.
        if ((numerator < 0) != (denominator < 0)) result.append('-');
        // Use long to avoid overflow on Integer.MIN_VALUE.
        long dividend = Math.abs((long) numerator), divisor = Math.abs((long) denominator);
        result.append(dividend / divisor);
        long remainder = dividend % divisor;
        if (remainder == 0) return result.toString();
        result.append('.');
        Map<Long, Integer> positions = new HashMap<>();
        while (remainder != 0) {
            // If this remainder was seen before, the cycle starts at that position.
            Integer repeated = positions.putIfAbsent(remainder, result.length());
            if (repeated != null) {
                result.insert(repeated.intValue(), '(').append(')');
                break;
            }
            // Next digit: multiply the remainder by 10 and divide.
            remainder *= 10;
            result.append(remainder / divisor);
            remainder %= divisor;
        }
        return result.toString();
    }
}
