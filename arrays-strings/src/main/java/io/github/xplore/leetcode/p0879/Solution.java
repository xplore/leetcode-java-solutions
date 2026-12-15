package io.github.xplore.leetcode.p0879;

import java.util.*;
import java.math.*;

public class Solution {
    public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
        final int MOD = 1_000_000_007;
        int[][] dp = new int[n + 1][minProfit + 1];
        dp[0][0] = 1;
        for (int k = 0; k < group.length; k++) {
            int g = group[k], p = profit[k];
            for (int i = n; i >= g; i--) {
                for (int j = minProfit; j >= 0; j--) {
                    int v = dp[i - g][j];
                    if (v == 0) continue;
                    int nj = Math.min(minProfit, j + p);
                    int s = dp[i][nj] + v;
                    if (s >= MOD) s -= MOD;
                    dp[i][nj] = s;
                }
            }
        }
        long res = 0;
        for (int i = 0; i <= n; i++) res += dp[i][minProfit];
        return (int) (res % MOD);
    }
}
