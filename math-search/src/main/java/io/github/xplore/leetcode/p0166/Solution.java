package io.github.xplore.leetcode.p0166;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public String fractionToDecimal(int numerator, int denominator) {
        if (numerator == 0) return "0";
        StringBuilder result = new StringBuilder();
        if ((numerator < 0) != (denominator < 0)) result.append('-');
        long dividend = Math.abs((long) numerator), divisor = Math.abs((long) denominator);
        result.append(dividend / divisor);
        long remainder = dividend % divisor;
        if (remainder == 0) return result.toString();
        result.append('.');
        Map<Long, Integer> positions = new HashMap<>();
        while (remainder != 0) {
            Integer repeated = positions.putIfAbsent(remainder, result.length());
            if (repeated != null) {
                result.insert(repeated.intValue(), '(').append(')');
                break;
            }
            remainder *= 10;
            result.append(remainder / divisor);
            remainder %= divisor;
        }
        return result.toString();
    }
}
