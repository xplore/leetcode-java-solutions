package io.github.xplore.leetcode.p0446;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        List<Map<Long, Integer>> counts = new ArrayList<>(nums.length);
        int total = 0;
        for (int i = 0; i < nums.length; i++) {
            Map<Long, Integer> current = new HashMap<>();
            for (int j = 0; j < i; j++) {
                long difference = (long) nums[i] - nums[j];
                int extended = counts.get(j).getOrDefault(difference, 0);
                total += extended;
                current.merge(difference, extended + 1, Integer::sum);
            }
            counts.add(current);
        }
        return total;
    }
}
