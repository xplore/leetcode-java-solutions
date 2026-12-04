package io.github.xplore.leetcode.p0315;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<Integer> countSmaller(int[] nums) {
        int minimum = nums[0], maximum = nums[0];
        for (int value : nums) {
            minimum = Math.min(minimum, value);
            maximum = Math.max(maximum, value);
        }
        int[] tree = new int[maximum - minimum + 2];
        Integer[] result = new Integer[nums.length];
        for (int i = nums.length - 1; i >= 0; i--) {
            int rank = nums[i] - minimum + 1;
            int count = 0;
            for (int index = rank - 1; index > 0; index -= index & -index) count += tree[index];
            result[i] = count;
            for (int index = rank; index < tree.length; index += index & -index) tree[index]++;
        }
        return Arrays.asList(result);
    }
}
