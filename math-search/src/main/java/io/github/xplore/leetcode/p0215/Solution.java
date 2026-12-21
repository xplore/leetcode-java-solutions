package io.github.xplore.leetcode.p0215;

import java.util.*;
import java.math.*;

// Approach: quickselect with a random pivot and three-way partition.
// The element at sorted index n-k is the answer; keep only the side that contains that index.
// Time: O(n) average, Space: O(1).
import java.util.concurrent.ThreadLocalRandom;
public class Solution {
    public int findKthLargest(int[] nums, int rank) {
        int target = nums.length - rank, left = 0, right = nums.length - 1;
        while (left <= right) {
            int pivot = nums[ThreadLocalRandom.current().nextInt(left, right + 1)];
            // Three-way partition: [< pivot][== pivot][> pivot].
            int lower = left, current = left, upper = right;
            while (current <= upper) {
                if (nums[current] < pivot) swap(nums, lower++, current++);
                else if (nums[current] > pivot) swap(nums, current, upper--);
                else current++;
            }
            // Narrow the search to the side containing the target index.
            if (target < lower) right = lower - 1;
            else if (target > upper) left = upper + 1;
            else return pivot;
        }
        throw new IllegalArgumentException();
    }
    private void swap(int[] nums, int first, int second) {
        int value = nums[first];
        nums[first] = nums[second];
        nums[second] = value;
    }
}
