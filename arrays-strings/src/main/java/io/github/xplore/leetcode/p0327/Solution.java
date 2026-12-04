package io.github.xplore.leetcode.p0327;

import java.util.*;
import java.math.*;

public class Solution {
    public int countRangeSum(int[] nums, int lower, int upper) {
        long[] prefix = new long[nums.length + 1];
        for (int i = 0; i < nums.length; i++) prefix[i + 1] = prefix[i] + nums[i];
        return count(prefix, new long[prefix.length], 0, prefix.length, lower, upper);
    }
    private int count(long[] prefix, long[] buffer, int start, int end, int lower, int upper) {
        if (end - start <= 1) return 0;
        int middle = (start + end) / 2;
        int total = count(prefix, buffer, start, middle, lower, upper)
                + count(prefix, buffer, middle, end, lower, upper);
        int low = middle, high = middle;
        for (int i = start; i < middle; i++) {
            while (low < end && prefix[low] - prefix[i] < lower) low++;
            while (high < end && prefix[high] - prefix[i] <= upper) high++;
            total += high - low;
        }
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
