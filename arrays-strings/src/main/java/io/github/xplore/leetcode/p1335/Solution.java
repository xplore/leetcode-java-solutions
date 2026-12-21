package io.github.xplore.leetcode.p1335;

import java.util.*;
import java.math.*;

public class Solution {
    public int minDifficulty(int[] jobDifficulty, int d) {
        int n = jobDifficulty.length;
        if (n < d) return -1;
        final int INF = 1 << 29;
        int[] dp = new int[n + 1];
        int[] nd = new int[n + 1];
        java.util.Arrays.fill(dp, INF);
        dp[0] = 0;
        for (int day = 1; day <= d; day++) {
            java.util.Arrays.fill(nd, INF);
            for (int i = day; i <= n; i++) {
                int mx = 0;
                int best = INF;
                // last day covers jobs j..i-1
                for (int j = i - 1; j >= day - 1; j--) {
                    if (jobDifficulty[j] > mx) mx = jobDifficulty[j];
                    int v = dp[j] + mx;
                    if (v < best) best = v;
                }
                nd[i] = best;
            }
            int[] t = dp; dp = nd; nd = t;
        }
        return dp[n];
    }
}
