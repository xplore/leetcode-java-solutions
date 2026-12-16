package io.github.xplore.leetcode.p0960;

import java.util.*;
import java.math.*;

public class Solution {
    public int minDeletionSize(String[] strs) {
        int n = strs.length, m = strs[0].length();
        char[][] g = new char[n][];
        for (int i = 0; i < n; i++) g[i] = strs[i].toCharArray();
        int[] dp = new int[m];
        int best = 0;
        for (int j = 0; j < m; j++) {
            dp[j] = 1;
            for (int i = 0; i < j; i++) {
                if (dp[i] + 1 <= dp[j]) continue;
                boolean ok = true;
                for (int r = 0; r < n; r++) {
                    if (g[r][i] > g[r][j]) {
                        ok = false;
                        break;
                    }
                }
                if (ok) dp[j] = dp[i] + 1;
            }
            if (dp[j] > best) best = dp[j];
        }
        return m - best;
    }
}
