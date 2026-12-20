package io.github.xplore.leetcode.p1278;

import java.util.*;
import java.math.*;

public class Solution {
    public int palindromePartition(String s, int k) {
        int n = s.length();
        int[][] cost = new int[n][n];
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                cost[i][j] = (len > 2 ? cost[i + 1][j - 1] : 0) + (s.charAt(i) == s.charAt(j) ? 0 : 1);
            }
        }
        int inf = Integer.MAX_VALUE / 2;
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = cost[0][i - 1];
        }
        for (int p = 2; p <= k; p++) {
            int[] nx = new int[n + 1];
            java.util.Arrays.fill(nx, inf);
            for (int i = p; i <= n; i++) {
                int b = inf;
                for (int j = p - 1; j < i; j++) {
                    int v = dp[j] + cost[j][i - 1];
                    if (v < b) {
                        b = v;
                    }
                }
                nx[i] = b;
            }
            dp = nx;
        }
        return dp[n];
    }
}
