package io.github.xplore.leetcode.p1269;

import java.util.*;
import java.math.*;

public class Solution {
    public int numWays(int steps, int arrLen) {
        final int mod = 1_000_000_007;
        int len = Math.min(arrLen, steps / 2 + 1);
        int[] dp = new int[len + 2];
        int[] nx = new int[len + 2];
        dp[1] = 1;
        for (int s = 1; s <= steps; s++) {
            int lim = Math.min(len, s + 1);
            for (int i = 1; i <= lim; i++) {
                long v = (long) dp[i] + dp[i - 1] + dp[i + 1];
                nx[i] = (int) (v % mod);
            }
            int[] t = dp;
            dp = nx;
            nx = t;
        }
        return dp[1];
    }
}
