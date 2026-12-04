package io.github.xplore.leetcode.p0047;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        do {
            List<Integer> permutation = new ArrayList<>(nums.length);
            for (int value : nums) permutation.add(value);
            result.add(permutation);
        } while (next(nums));
        return result;
    }
    private boolean next(int[] nums) {
        int pivot = nums.length - 2;
        while (pivot >= 0 && nums[pivot] >= nums[pivot + 1]) pivot--;
        if (pivot < 0) return false;
        int successor = nums.length - 1;
        while (nums[successor] <= nums[pivot]) successor--;
        swap(nums, pivot, successor);
        int left = pivot + 1, right = nums.length - 1;
        while (left < right) swap(nums, left++, right--);
        return true;
    }
    private void swap(int[] nums, int a, int b) {
        int value = nums[a];
        nums[a] = nums[b];
        nums[b] = value;
    }
}
