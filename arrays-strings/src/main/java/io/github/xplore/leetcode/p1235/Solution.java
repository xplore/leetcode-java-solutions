package io.github.xplore.leetcode.p1235;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        long[] keys = new long[n];
        for (int i = 0; i < n; i++) keys[i] = ((long) endTime[i] << 20) | i;
        Arrays.sort(keys);
        int[] ends = new int[n];
        int[] dp = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int idx = (int) (keys[i] & 0xFFFFF);
            ends[i] = endTime[idx];
            int s = startTime[idx];
            int lo = 0, hi = i;
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (ends[mid] <= s) lo = mid + 1;
                else hi = mid;
            }
            int take = dp[lo] + profit[idx];
            dp[i + 1] = Math.max(dp[i], take);
        }
        return dp[n];
    }
}
