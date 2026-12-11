package io.github.xplore.leetcode.p0730;

import java.util.*;
import java.math.*;

public class Solution {
    public int countPalindromicSubsequences(String s) {
        final int mod = 1_000_000_007;
        char[] c = s.toCharArray();
        int n = c.length;
        int[] next = new int[n], prev = new int[n], last = new int[4];
        java.util.Arrays.fill(last, -1);
        for (int i = 0; i < n; i++) { prev[i] = last[c[i] - 'a']; last[c[i] - 'a'] = i; }
        java.util.Arrays.fill(last, n);
        for (int i = n - 1; i >= 0; i--) { next[i] = last[c[i] - 'a']; last[c[i] - 'a'] = i; }
        int[][] dp = new int[n][n];
        for (int i = n - 1; i >= 0; i--) {
            dp[i][i] = 1;
            for (int j = i + 1; j < n; j++) {
                long value;
                if (c[i] != c[j]) {
                    value = (long) dp[i + 1][j] + dp[i][j - 1] - dp[i + 1][j - 1];
                } else {
                    int inner = i + 1 <= j - 1 ? dp[i + 1][j - 1] : 0;
                    int lo = next[i], hi = prev[j];
                    if (lo > hi) value = 2L * inner + 2;
                    else if (lo == hi) value = 2L * inner + 1;
                    else value = 2L * inner - (lo + 1 <= hi - 1 ? dp[lo + 1][hi - 1] : 0);
                }
                value %= mod;
                dp[i][j] = (int) (value < 0 ? value + mod : value);
            }
        }
        return dp[0][n - 1];
    }
}
