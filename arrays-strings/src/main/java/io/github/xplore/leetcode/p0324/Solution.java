package io.github.xplore.leetcode.p0324;

import java.util.*;
import java.math.*;

import java.util.concurrent.ThreadLocalRandom;
public class Solution {
    public void wiggleSort(int[] nums) {
        int n = nums.length;
        int median = select(nums, n / 2);
        int low = 0, current = 0, high = n - 1;
        while (current <= high) {
            int index = (1 + 2 * current) % (n | 1);
            if (nums[index] > median) {
                swap(nums, (1 + 2 * low++) % (n | 1), index);
                current++;
            } else if (nums[index] < median) {
                swap(nums, index, (1 + 2 * high--) % (n | 1));
            } else current++;
        }
    }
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
    private void swap(int[] nums, int a, int b) {
        int value = nums[a];
        nums[a] = nums[b];
        nums[b] = value;
    }
}
