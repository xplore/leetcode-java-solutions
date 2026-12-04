package io.github.xplore.leetcode.p0046;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        generate(nums, 0, result);
        return result;
    }
    private void generate(int[] nums, int start, List<List<Integer>> result) {
        if (start == nums.length) {
            List<Integer> permutation = new ArrayList<>(nums.length);
            for (int value : nums) permutation.add(value);
            result.add(permutation);
            return;
        }
        for (int i = start; i < nums.length; i++) {
            swap(nums, start, i);
            generate(nums, start + 1, result);
            swap(nums, start, i);
        }
    }
    private void swap(int[] nums, int a, int b) {
        int value = nums[a];
        nums[a] = nums[b];
        nums[b] = value;
    }
}
