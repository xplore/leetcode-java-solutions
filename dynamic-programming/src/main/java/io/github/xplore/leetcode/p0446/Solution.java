package io.github.xplore.leetcode.p0446;

import java.util.*;
import java.math.*;

// Approach: DP with a hash map per index: counts[i][d] = number of arithmetic subsequences (length >= 2) ending at i with difference d.
// Time: O(n^2), Space: O(n^2).
import java.util.*;
public class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        List<Map<Long, Integer>> counts = new ArrayList<>(nums.length);
        int total = 0;
        for (int numIndex = 0; numIndex < nums.length; numIndex++) {
            Map<Long, Integer> current = new HashMap<>();
            for (int innerIndex = 0; innerIndex < numIndex; innerIndex++) {
                long difference = (long) nums[numIndex] - nums[innerIndex];
                // Subsequences ending at the earlier element that can be extended by this element.
                int extended = counts.get(innerIndex).getOrDefault(difference, 0);
                // Each extension forms a subsequence of length >= 3.
                total += extended;
                current.merge(difference, extended + 1, Integer::sum);
            }
            counts.add(current);
        }
        return total;
    }
}
