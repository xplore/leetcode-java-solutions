package io.github.xplore.leetcode.p0013;

import java.util.*;
import java.math.*;

public class Solution {
    public int romanToInt(String s) {
        int total = 0;
        int previous = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            int value = switch (s.charAt(i)) {
                case 'I' -> 1;
                case 'V' -> 5;
                case 'X' -> 10;
                case 'L' -> 50;
                case 'C' -> 100;
                case 'D' -> 500;
                case 'M' -> 1000;
                default -> throw new IllegalArgumentException("Invalid Roman numeral");
            };
            total += value < previous ? -value : value;
            previous = value;
        }
        return total;
    }
}
