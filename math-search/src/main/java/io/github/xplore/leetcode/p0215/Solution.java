package io.github.xplore.leetcode.p0215;

import java.util.*;
import java.math.*;

import java.util.concurrent.ThreadLocalRandom;
public class Solution {
    public int findKthLargest(int[] nums, int k) {
        int target = nums.length - k, left = 0, right = nums.length - 1;
        while (left <= right) {
            int pivot = nums[ThreadLocalRandom.current().nextInt(left, right + 1)];
            int lower = left, current = left, upper = right;
            while (current <= upper) {
                if (nums[current] < pivot) swap(nums, lower++, current++);
                else if (nums[current] > pivot) swap(nums, current, upper--);
                else current++;
            }
            if (target < lower) right = lower - 1;
            else if (target > upper) left = upper + 1;
            else return pivot;
        }
        throw new IllegalArgumentException();
    }
    private void swap(int[] nums, int a, int b) {
        int value = nums[a];
        nums[a] = nums[b];
        nums[b] = value;
    }
}
