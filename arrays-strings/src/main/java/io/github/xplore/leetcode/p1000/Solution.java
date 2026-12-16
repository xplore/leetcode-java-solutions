package io.github.xplore.leetcode.p1000;

import java.util.*;
import java.math.*;

public class Solution {
    public int mergeStones(int[] stones, int k) {
        int n = stones.length;
        if ((n - 1) % (k - 1) != 0) {
            return -1;
        }
        int[] sum = new int[n + 1];
        for (int i = 0; i < n; i++) {
            sum[i + 1] = sum[i] + stones[i];
        }
        int[][] dp = new int[n][n];
        for (int len = k; len <= n; len++) {
            for (int i = 0; i + len <= n; i++) {
                int j = i + len - 1;
                int best = Integer.MAX_VALUE;
                for (int m = i; m < j; m += k - 1) {
                    int v = dp[i][m] + dp[m + 1][j];
                    if (v < best) best = v;
                }
                if ((len - 1) % (k - 1) == 0) {
                    best += sum[j + 1] - sum[i];
                }
                dp[i][j] = best;
            }
        }
        return dp[0][n - 1];
    }
}
