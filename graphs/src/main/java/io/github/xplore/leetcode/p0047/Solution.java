package io.github.xplore.leetcode.p0047;

import java.util.*;
import java.math.*;

// Approach: sort, then iterate through permutations in lexicographic order using the next-permutation algorithm.
// This naturally produces each distinct permutation exactly once.
// Time: O(n * n!), Space: O(n) for output.
import java.util.*;
public class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        // Sorted array is the first permutation.
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        // Record the current permutation and advance to the next one.
        do {
            List<Integer> permutation = new ArrayList<>(nums.length);
            for (int value : nums) permutation.add(value);
            result.add(permutation);
        } while (next(nums));
        return result;
    }
    // Standard next-permutation: find the pivot, swap with the next larger value, reverse the suffix.
    private boolean next(int[] nums) {
        int pivot = nums.length - 2;
        while (pivot >= 0 && nums[pivot] >= nums[pivot + 1]) pivot--;
        // No larger permutation exists: finished.
        if (pivot < 0) return false;
        int successor = nums.length - 1;
        while (nums[successor] <= nums[pivot]) successor--;
        swap(nums, pivot, successor);
        int left = pivot + 1, right = nums.length - 1;
        while (left < right) swap(nums, left++, right--);
        return true;
    }
    private void swap(int[] nums, int first, int second) {
        int value = nums[first];
        nums[first] = nums[second];
        nums[second] = value;
    }
}
