package io.github.xplore.leetcode.p0956;

import java.util.*;
import java.math.*;

// Approach: DP over the difference between two supports; memo[d] = tallest height of the taller support when the difference is d.
// For each rod: add it to the taller, add it to the shorter, or skip it.
// Time: O(n * sum), Space: O(sum).
import java.util.*;

public class Solution {
    public int tallestBillboard(int[] rods) {
        int sum = 0;
        for (int rod : rods) sum += rod;
        int half = sum / 2;
        int[] memo = new int[half + 1];
        Arrays.fill(memo, -1);
        memo[0] = 0;
        int[] tmp = new int[half + 1];
        for (int rod : rods) {
            // tmp starts as a copy (option: skip the rod).
            System.arraycopy(memo, 0, tmp, 0, half + 1);
            for (int direction = 0; direction <= half; direction++) {
                if (memo[direction] < 0) continue;
                int taller = memo[direction];
                // Add the rod to the taller side (difference grows).
                if (direction + rod <= half && tmp[direction + rod] < taller + rod) tmp[direction + rod] = taller + rod;
                // Add the rod to the shorter side (difference shrinks or flips).
                if (rod <= direction) {
                    if (tmp[direction - rod] < taller) tmp[direction - rod] = taller;
                } else {
                    int nextDifference = rod - direction;
                    if (nextDifference <= half && tmp[nextDifference] < taller - direction + rod) tmp[nextDifference] = taller - direction + rod;
                }
            }
            int[] values = memo;
            memo = tmp;
            tmp = values;
        }
        return memo[0];
    }
}
