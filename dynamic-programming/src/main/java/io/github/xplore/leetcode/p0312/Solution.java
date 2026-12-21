package io.github.xplore.leetcode.p0312;

import java.util.*;
import java.math.*;

// Approach: interval DP. best[left][right] = max coins from bursting all balloons strictly between left and right;
// choose which balloon 'last' is burst last in that interval.
// Time: O(n^3), Space: O(n^2).
public class Solution {
    public int maxCoins(int[] nums) {
        // Pad with 1s on both sides and drop zero-value balloons (they never help).
        int[] values = new int[nums.length + 2];
        int paddedLength = 1;
        values[0] = 1;
        for (int value : nums) if (value > 0) values[paddedLength++] = value;
        values[paddedLength++] = 1;
        int[][] best = new int[paddedLength][paddedLength];
        // Solve intervals by increasing size.
        for (int gap = 2; gap < paddedLength; gap++) {
            for (int left = 0; left + gap < paddedLength; left++) {
                int right = left + gap;
                int boundary = values[left] * values[right];
                // 'last' is the final balloon burst between left and right.
                for (int last = left + 1; last < right; last++) {
                    best[left][right] = Math.max(best[left][right],
                            best[left][last] + best[last][right] + boundary * values[last]);
                }
            }
        }
        return best[0][paddedLength - 1];
    }
}
