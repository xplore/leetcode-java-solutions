package io.github.xplore.leetcode.p0152;

import java.util.*;
import java.math.*;

public class Solution {
    public int maxProduct(int[] nums) {
        int minimum = nums[0], maximum = nums[0], best = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int value = nums[i];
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
