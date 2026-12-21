package io.github.xplore.leetcode.p0327;

import java.util.*;
import java.math.*;

// Approach: merge sort on prefix sums; while merging, for each left element count right elements whose difference lies in [lower, upper]
// using two moving pointers.
// Time: O(n log n), Space: O(n).
public class Solution {
    public int countRangeSum(int[] nums, int lower, int upper) {
        long[] prefix = new long[nums.length + 1];
        for (int numIndex = 0; numIndex < nums.length; numIndex++) prefix[numIndex + 1] = prefix[numIndex] + nums[numIndex];
        return count(prefix, new long[prefix.length], 0, prefix.length, lower, upper);
    }
    private int count(long[] prefix, long[] buffer, int start, int end, int lower, int upper) {
        // A single prefix sum has no pairs.
        if (end - start <= 1) return 0;
        int middle = (start + end) / 2;
        int total = count(prefix, buffer, start, middle, lower, upper)
                + count(prefix, buffer, middle, end, lower, upper);
        // Count pairs (i in left half, j in right half) with lower <= prefix[j] - prefix[i] <= upper.
        int low = middle, high = middle;
        for (int index = start; index < middle; index++) {
            while (low < end && prefix[low] - prefix[index] < lower) low++;
            while (high < end && prefix[high] - prefix[index] <= upper) high++;
            total += high - low;
        }
        // Merge the two sorted halves.
        int left = start, right = middle, write = start;
        while (left < middle && right < end) {
            buffer[write++] = prefix[left] <= prefix[right] ? prefix[left++] : prefix[right++];
        }
        while (left < middle) buffer[write++] = prefix[left++];
        while (right < end) buffer[write++] = prefix[right++];
        System.arraycopy(buffer, start, prefix, start, end - start);
        return total;
    }
}
