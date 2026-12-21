package io.github.xplore.leetcode.p0031;

import java.util.*;
import java.math.*;

// Approach: standard next-permutation algorithm.
// 1) Find the rightmost position whose value is smaller than its successor (the pivot).
// 2) Swap it with the smallest larger value to its right.
// 3) Reverse the suffix so it is the smallest arrangement.
// Time: O(n), Space: O(1).
public class Solution {
    public void nextPermutation(int[] nums) {
        // Find the pivot: last index where nums[pivot] < nums[pivot + 1].
        int pivot = nums.length - 2;
        while (pivot >= 0 && nums[pivot] >= nums[pivot + 1]) pivot--;
        // Swap the pivot with the next larger value from the right side.
        if (pivot >= 0) {
            int successor = nums.length - 1;
            while (nums[successor] <= nums[pivot]) successor--;
            swap(nums, pivot, successor);
        }
        // Reverse the suffix to make it the smallest possible order (also handles the last permutation).
        int left = pivot + 1, right = nums.length - 1;
        while (left < right) swap(nums, left++, right--);
    }
    private void swap(int[] nums, int first, int second) {
        int value = nums[first];
        nums[first] = nums[second];
        nums[second] = value;
    }
}
