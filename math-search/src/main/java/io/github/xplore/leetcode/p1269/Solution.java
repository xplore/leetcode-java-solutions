package io.github.xplore.leetcode.p1269;

import java.util.*;
import java.math.*;

// Approach: DP over steps and positions: ways[pos] = ways to be at pos; each step comes from staying, or moving from the left or right neighbour. Only positions up to steps/2 matter (must return).
// Time: O(steps * min(steps, arrLen)), Space: O(min(steps, arrLen)).
public class Solution {
    public int numWays(int steps, int arrLen) {
        final int mod = 1_000_000_007;
        // The pointer never needs to go further than steps / 2 (it has to come back).
        int len = Math.min(arrLen, steps / 2 + 1);
        int[] memo = new int[len + 2];
        int[] nextValues = new int[len + 2];
        // Before any step the pointer is at position 0 (index 1 here, with padding).
        memo[1] = 1;
        for (int sum = 1; sum <= steps; sum++) {
            int lim = Math.min(len, sum + 1);
            for (int index = 1; index <= lim; index++) {
                // Ways = stay + arrive from the left + arrive from the right.
                long toNode = (long) memo[index] + memo[index - 1] + memo[index + 1];
                nextValues[index] = (int) (toNode % mod);
            }
            // Swap the rolling arrays.
            int[] values = memo;
            memo = nextValues;
            nextValues = values;
        }
        return memo[1];
    }
}
