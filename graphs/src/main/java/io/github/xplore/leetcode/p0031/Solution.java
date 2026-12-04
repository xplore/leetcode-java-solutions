package io.github.xplore.leetcode.p0031;

import java.util.*;
import java.math.*;

public class Solution {
    public void nextPermutation(int[] nums) {
        int pivot = nums.length - 2;
        while (pivot >= 0 && nums[pivot] >= nums[pivot + 1]) pivot--;
        if (pivot >= 0) {
            int successor = nums.length - 1;
            while (nums[successor] <= nums[pivot]) successor--;
            swap(nums, pivot, successor);
        }
        int left = pivot + 1, right = nums.length - 1;
        while (left < right) swap(nums, left++, right--);
    }
    private void swap(int[] nums, int a, int b) {
        int value = nums[a];
        nums[a] = nums[b];
        nums[b] = value;
    }
}
