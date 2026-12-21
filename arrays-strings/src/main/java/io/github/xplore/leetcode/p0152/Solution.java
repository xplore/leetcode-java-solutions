package io.github.xplore.leetcode.p0152;

import java.util.*;
import java.math.*;

// Approach: track the maximum and minimum product ending here (a negative number swaps them).
// Time: O(n), Space: O(1).
public class Solution {
    public int maxProduct(int[] nums) {
        int minimum = nums[0], maximum = nums[0], best = nums[0];
        for (int numIndex = 1; numIndex < nums.length; numIndex++) {
            int value = nums[numIndex];
            // A negative number turns the largest product into the smallest and vice versa.
            if (value < 0) {
                int swap = minimum;
                minimum = maximum;
                maximum = swap;
            }
            maximum = Math.max(value, maximum * value);
            minimum = Math.min(value, minimum * value);
            best = Math.max(best, maximum);
        }
        return best;
    }
}
