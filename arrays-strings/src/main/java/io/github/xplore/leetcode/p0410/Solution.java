package io.github.xplore.leetcode.p0410;

import java.util.*;
import java.math.*;

public class Solution {
    public int splitArray(int[] nums, int k) {
        int low = 0, high = 0;
        for (int value : nums) {
            low = Math.max(low, value);
            high += value;
        }
        while (low < high) {
            int limit = low + (high - low) / 2;
            int groups = 1, sum = 0;
            for (int value : nums) {
                if (sum + value > limit) {
                    groups++;
                    sum = value;
                } else sum += value;
            }
            if (groups <= k) high = limit;
            else low = limit + 1;
        }
        return low;
    }
}
