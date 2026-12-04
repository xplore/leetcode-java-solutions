package io.github.xplore.leetcode.p0001;

import java.util.*;
import java.math.*;

import java.util.HashMap;
import java.util.Map;

public class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> indexByValue = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer previous = indexByValue.get(target - nums[i]);
            if (previous != null) {
                return new int[]{previous, i};
            }
            indexByValue.put(nums[i], i);
        }
        return new int[0];
    }
}
