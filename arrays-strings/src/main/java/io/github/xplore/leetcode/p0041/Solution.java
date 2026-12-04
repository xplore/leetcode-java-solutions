package io.github.xplore.leetcode.p0041;

import java.util.*;
import java.math.*;

public class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int destination = nums[i] - 1;
                int displaced = nums[destination];
                nums[destination] = nums[i];
                nums[i] = displaced;
            }
        }
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) return i + 1;
        }
        return n + 1;
    }
}
