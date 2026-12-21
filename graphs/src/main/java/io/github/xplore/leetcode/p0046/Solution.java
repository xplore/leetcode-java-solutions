package io.github.xplore.leetcode.p0046;

import java.util.*;
import java.math.*;

// Approach: backtracking by swapping.
// At depth 'start' we swap each remaining element into that position, recurse, then swap back.
// Time: O(n * n!), Space: O(n) recursion.
import java.util.*;
public class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        generate(nums, 0, result);
        return result;
    }
    private void generate(int[] nums, int start, List<List<Integer>> result) {
        // All positions fixed: record the permutation.
        if (start == nums.length) {
            List<Integer> permutation = new ArrayList<>(nums.length);
            for (int value : nums) permutation.add(value);
            result.add(permutation);
            return;
        }
        // Choose which element goes at index 'start'.
        for (int numIndex = start; numIndex < nums.length; numIndex++) {
            // Swap in, recurse, then swap back to restore the array.
            swap(nums, start, numIndex);
            generate(nums, start + 1, result);
            swap(nums, start, numIndex);
        }
    }
    private void swap(int[] nums, int first, int second) {
        int value = nums[first];
        nums[first] = nums[second];
        nums[second] = value;
    }
}
