package io.github.xplore.leetcode.p0013;

import java.util.*;
import java.math.*;

// Approach: scan from right to left.
// A symbol smaller than the one to its right is subtracted (like IV = 4); otherwise it is added.
// Time: O(n), Space: O(1).
public class Solution {
    public int romanToInt(String text) {
        int total = 0;
        int previous = 0;
        for (int index = text.length() - 1; index >= 0; index--) {
            // Value of the current Roman symbol.
            int value = switch (text.charAt(index)) {
                case 'I' -> 1;
                case 'V' -> 5;
                case 'X' -> 10;
                case 'L' -> 50;
                case 'C' -> 100;
                case 'D' -> 500;
                case 'M' -> 1000;
                default -> throw new IllegalArgumentException("Invalid Roman numeral");
            };
            // Subtract when a smaller symbol precedes a larger one, otherwise add.
            total += value < previous ? -value : value;
            previous = value;
        }
        return total;
    }
}
