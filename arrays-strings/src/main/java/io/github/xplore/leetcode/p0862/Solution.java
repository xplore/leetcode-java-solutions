package io.github.xplore.leetcode.p0862;

import java.util.*;
import java.math.*;

// Approach: prefix sums and a monotonic deque of indices with increasing prefix values.
// Pop from the front while the window sum reaches k (record the length); pop from the back while the new prefix is smaller.
// Time: O(n), Space: O(n).
public class Solution {
    public int shortestSubarray(int[] nums, int target) {
        int numsLength = nums.length;
        long[] pre = new long[numsLength + 1];
        for (int numsIndex = 0; numsIndex < numsLength; numsIndex++) pre[numsIndex + 1] = pre[numsIndex] + nums[numsIndex];
        int[] deque = new int[numsLength + 1];
        int head = 0, tail = 0, ans = numsLength + 1;
        for (int numsIndex = 0; numsIndex <= numsLength; numsIndex++) {
            // The front index gives a subarray with sum >= k: record it and drop it.
            while (head < tail && pre[numsIndex] - pre[deque[head]] >= target) {
                ans = Math.min(ans, numsIndex - deque[head++]);
            }
            // Keep prefix sums increasing: a larger earlier prefix is never useful.
            while (head < tail && pre[deque[tail - 1]] >= pre[numsIndex]) tail--;
            deque[tail++] = numsIndex;
        }
        return ans <= numsLength ? ans : -1;
    }
}
