package io.github.xplore.leetcode.p0312;

import java.util.*;
import java.math.*;

public class Solution {
    public int maxCoins(int[] nums) {
        int[] values = new int[nums.length + 2];
        int count = 1;
        values[0] = 1;
        for (int value : nums) if (value > 0) values[count++] = value;
        values[count++] = 1;
        int[][] best = new int[count][count];
        for (int gap = 2; gap < count; gap++) {
            for (int left = 0; left + gap < count; left++) {
                int right = left + gap;
                int boundary = values[left] * values[right];
                for (int last = left + 1; last < right; last++) {
                    best[left][right] = Math.max(best[left][right],
                            best[left][last] + best[last][right] + boundary * values[last]);
                }
            }
        }
        return best[0][count - 1];
    }
}
