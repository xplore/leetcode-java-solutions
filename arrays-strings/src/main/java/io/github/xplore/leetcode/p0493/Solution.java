package io.github.xplore.leetcode.p0493;

import java.util.*;
import java.math.*;

// Approach: merge sort; before merging two sorted halves, count pairs (i in left, j in right) with nums[i] > 2 * nums[j] using a moving pointer.
// Time: O(n log n), Space: O(n).
public class Solution {
    public int reversePairs(int[] nums) {
        return sort(nums, new int[nums.length], 0, nums.length);
    }
    private int sort(int[] nums, int[] buffer, int start, int end) {
        if (end - start <= 1) return 0;
        int middle = (start + end) / 2;
        int count = sort(nums, buffer, start, middle) + sort(nums, buffer, middle, end);
        // Count important reverse pairs for each left element.
        int right = middle;
        for (int left = start; left < middle; left++) {
            while (right < end && nums[left] > 2L * nums[right]) right++;
            count += right - middle;
        }
        // Merge the sorted halves.
        int left = start;
        right = middle;
        int write = start;
        while (left < middle && right < end) {
            buffer[write++] = nums[left] <= nums[right] ? nums[left++] : nums[right++];
        }
        while (left < middle) buffer[write++] = nums[left++];
        while (right < end) buffer[write++] = nums[right++];
        System.arraycopy(buffer, start, nums, start, end - start);
        return count;
    }
}
