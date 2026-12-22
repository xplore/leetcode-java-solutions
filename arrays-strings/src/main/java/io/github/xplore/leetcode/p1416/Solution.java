package io.github.xplore.leetcode.p1416;

import java.util.*;
import java.math.*;

// Approach: ways[position] counts splits of the suffix starting at position into numbers in [1, k] without leading zeros.
// For each start, extend the number digit by digit while it stays at most k and add the ways of the remainder.
// Time: O(length * log k), Space: O(length)
public class Solution {
    public int numberOfArrays(String s, int k) {
        final int modulo = 1_000_000_007;
        int digitCount = s.length();
        long upperBound = k;

        // ways[digitCount] = 1 means an empty suffix has one valid split
        int[] ways = new int[digitCount + 1];
        ways[digitCount] = 1;

        for (int startPosition = digitCount - 1; startPosition >= 0; startPosition--) {
            // A number cannot start with zero
            if (s.charAt(startPosition) == '0') {
                continue;
            }
            long currentValue = 0;
            int total = 0;
            // Extend the number while it stays within k
            for (int endPosition = startPosition; endPosition < digitCount; endPosition++) {
                currentValue = currentValue * 10 + (s.charAt(endPosition) - '0');
                if (currentValue > upperBound) {
                    break;
                }
                total += ways[endPosition + 1];
                if (total >= modulo) {
                    total -= modulo;
                }
            }
            ways[startPosition] = total;
        }
        return ways[0];
    }
}
