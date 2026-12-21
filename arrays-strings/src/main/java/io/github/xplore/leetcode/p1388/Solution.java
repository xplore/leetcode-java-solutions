package io.github.xplore.leetcode.p1388;

import java.util.*;
import java.math.*;

// Approach: circular constraint: run a 'pick n/3 non-adjacent slices' DP twice, once excluding the first slice and once excluding the last, and take the larger.
// Time: O(n * n/3), Space: O(n/3).
public class Solution {
    public int maxSizeSlices(int[] slices) {
        int slicesLength = slices.length, count = slicesLength / 3;
        // Cannot take both first and last: try without the last, then without the first.
        return Math.max(solve(slices, 0, slicesLength - 2, count), solve(slices, 1, slicesLength - 1, count));
    }

    private int solve(int[] firstValues, int from, int lastIndex, int limit) {
        final int NEG = Integer.MIN_VALUE / 2;
        int[] twoBack = new int[limit + 1], oneBack = new int[limit + 1], cur = new int[limit + 1];
        // Two rows back, one row back and the current row of the DP.
        for (int innerIndex = 1; innerIndex <= limit; innerIndex++) { twoBack[innerIndex] = NEG; oneBack[innerIndex] = NEG; }
        for (int index = from; index <= lastIndex; index++) {
            cur[0] = 0;
            for (int innerIndex = 1; innerIndex <= limit; innerIndex++) {
                // Take this slice (adds to the state two back) or skip it.
                int take = twoBack[innerIndex - 1] + firstValues[index];
                cur[innerIndex] = Math.max(oneBack[innerIndex], take);
            }
            int[] values = twoBack; twoBack = oneBack; oneBack = cur; cur = values;
        }
        return oneBack[limit];
    }
}
