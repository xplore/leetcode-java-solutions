package io.github.xplore.leetcode.p0741;

import java.util.*;
import java.math.*;

public class Solution {
    public int cherryPickup(int[][] grid) {
        final int none = Integer.MIN_VALUE / 2;
        int n = grid.length;
        int[][] dp = new int[n][n];
        for (int[] row : dp) java.util.Arrays.fill(row, none);
        dp[0][0] = grid[0][0];
        for (int t = 1; t <= 2 * n - 2; t++) {
            int lo = Math.max(0, t - n + 1), hi = Math.min(n - 1, t);
            for (int r1 = hi; r1 >= lo; r1--) {
                for (int r2 = hi; r2 >= r1; r2--) {
                    int a = grid[r1][t - r1], b = grid[r2][t - r2];
                    if (a < 0 || b < 0) { dp[r1][r2] = none; continue; }
                    int prev = dp[r1][r2];
                    if (r1 > 0) prev = Math.max(prev, dp[r1 - 1][r2]);
                    if (r2 > 0) prev = Math.max(prev, dp[r1][r2 - 1]);
                    if (r1 > 0 && r2 > 0) prev = Math.max(prev, dp[r1 - 1][r2 - 1]);
                    dp[r1][r2] = prev < 0 ? none : prev + a + (r1 == r2 ? 0 : b);
                }
            }
        }
        return Math.max(0, dp[n - 1][n - 1]);
    }
}
