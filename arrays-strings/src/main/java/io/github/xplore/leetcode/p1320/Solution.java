package io.github.xplore.leetcode.p1320;

import java.util.*;
import java.math.*;

public class Solution {
    public int minimumDistance(String word) {
        final int INF = 1 << 28;
        int[] dp = new int[27];
        int[] nd = new int[27];
        java.util.Arrays.fill(dp, INF);
        int n = word.length();
        int prev = word.charAt(0) - 'A';
        dp[26] = 0;
        for (int i = 1; i < n; i++) {
            int c = word.charAt(i) - 'A';
            java.util.Arrays.fill(nd, INF);
            int dpc = dist(prev, c);
            for (int j = 0; j < 27; j++) {
                if (dp[j] >= INF) continue;
                // same finger moves prev -> c
                if (dp[j] + dpc < nd[j]) nd[j] = dp[j] + dpc;
                // other finger (at j) moves to c; prev finger stays
                int cost = j == 26 ? 0 : dist(j, c);
                if (dp[j] + cost < nd[prev]) nd[prev] = dp[j] + cost;
            }
            int[] t = dp; dp = nd; nd = t;
            prev = c;
        }
        int ans = INF;
        for (int v : dp) ans = Math.min(ans, v);
        return ans;
    }

    private static int dist(int a, int b) {
        return Math.abs(a / 6 - b / 6) + Math.abs(a % 6 - b % 6);
    }
}
