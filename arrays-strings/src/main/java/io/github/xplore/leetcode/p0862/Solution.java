package io.github.xplore.leetcode.p0862;

import java.util.*;
import java.math.*;

public class Solution {
    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;
        long[] pre = new long[n + 1];
        for (int i = 0; i < n; i++) pre[i + 1] = pre[i] + nums[i];
        int[] dq = new int[n + 1];
        int head = 0, tail = 0, ans = n + 1;
        for (int i = 0; i <= n; i++) {
            while (head < tail && pre[i] - pre[dq[head]] >= k) {
                ans = Math.min(ans, i - dq[head++]);
            }
            while (head < tail && pre[dq[tail - 1]] >= pre[i]) tail--;
            dq[tail++] = i;
        }
        return ans <= n ? ans : -1;
    }
}
