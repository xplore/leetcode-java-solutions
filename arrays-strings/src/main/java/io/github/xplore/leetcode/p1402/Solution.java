package io.github.xplore.leetcode.p1402;

import java.util.*;
import java.math.*;

// Approach: Sort ascending and walk from the largest dish, keeping a running suffix sum.
// While the suffix sum stays positive, adding one more dish to the front raises the total by that sum.
// Time: O(n log n), Space: O(1) extra
import java.util.Arrays;

public class Solution {
    public int maxSatisfaction(int[] satisfaction) {
        // Sort so the best dishes are cooked last (largest multipliers)
        Arrays.sort(satisfaction);
        int suffixSum = 0;
        int totalSatisfaction = 0;

        // Add dishes from the largest down while the suffix sum is still positive
        for (int dishIndex = satisfaction.length - 1; dishIndex >= 0; dishIndex--) {
            suffixSum += satisfaction[dishIndex];
            if (suffixSum <= 0) {
                break;
            }
            totalSatisfaction += suffixSum;
        }
        return totalSatisfaction;
    }
}
