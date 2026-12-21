package io.github.xplore.leetcode.p0324;

import java.util.*;
import java.math.*;

// Approach: find the median (quickselect), then 3-way partition using a virtual index mapping that places larger values at odd positions
// and smaller values at even positions, from the ends toward the middle.
// Time: O(n) average, Space: O(1).
import java.util.concurrent.ThreadLocalRandom;
public class Solution {
    public void wiggleSort(int[] nums) {
        int numsLength = nums.length;
        // Median via quickselect.
        int median = select(nums, numsLength / 2);
        int low = 0, current = 0, high = numsLength - 1;
        while (current <= high) {
            // Virtual index: odd slots first, then even slots ((1 + 2i) mod (n | 1)).
            int index = (1 + 2 * current) % (numsLength | 1);
            if (nums[index] > median) {
                swap(nums, (1 + 2 * low++) % (numsLength | 1), index);
                current++;
            } else if (nums[index] < median) {
                swap(nums, index, (1 + 2 * high--) % (numsLength | 1));
            } else current++;
        }
    }
    // Quickselect with a random pivot and 3-way partition.
    private int select(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (true) {
            int pivot = nums[ThreadLocalRandom.current().nextInt(left, right + 1)];
            int low = left, current = left, high = right;
            while (current <= high) {
                if (nums[current] < pivot) swap(nums, low++, current++);
                else if (nums[current] > pivot) swap(nums, current, high--);
                else current++;
            }
            if (target < low) right = low - 1;
            else if (target > high) left = high + 1;
            else return pivot;
        }
    }
    private void swap(int[] nums, int first, int second) {
        int value = nums[first];
        nums[first] = nums[second];
        nums[second] = value;
    }
}
