package io.github.xplore.leetcode.p0315;

import java.util.*;
import java.math.*;

// Approach: Fenwick tree over the value range; process from right to left, counting smaller values already inserted.
// Time: O(n log R), Space: O(R).
import java.util.*;
public class Solution {
    public List<Integer> countSmaller(int[] nums) {
        int minimum = nums[0], maximum = nums[0];
        for (int value : nums) {
            minimum = Math.min(minimum, value);
            maximum = Math.max(maximum, value);
        }
        int[] tree = new int[maximum - minimum + 2];
        Integer[] result = new Integer[nums.length];
        for (int position = nums.length - 1; position >= 0; position--) {
            // Shift values so the smallest maps to rank 1.
            int rank = nums[position] - minimum + 1;
            int smallerCount = 0;
            // Query: how many values less than this one were seen to the right.
            for (int index = rank - 1; index > 0; index -= index & -index) smallerCount += tree[index];
            result[position] = smallerCount;
            // Insert this value.
            for (int index = rank; index < tree.length; index += index & -index) tree[index]++;
        }
        return Arrays.asList(result);
    }
}
