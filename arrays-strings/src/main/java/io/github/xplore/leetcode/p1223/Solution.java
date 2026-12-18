package io.github.xplore.leetcode.p1223;

import java.util.*;
import java.math.*;

public class Solution {
    public int dieSimulator(int n, int[] rollMax) {
        final int MOD = 1_000_000_007;
        long[][] f = new long[n + 1][6];
        long[] total = new long[n + 1];
        total[0] = 1;
        for (int i = 1; i <= n; i++) {
            long sum = 0;
            for (int j = 0; j < 6; j++) {
                long v = total[i - 1];
                int p = i - rollMax[j] - 1;
                if (p == 0) v -= 1;
                else if (p > 0) v -= total[p] - f[p][j];
                v %= MOD;
                if (v < 0) v += MOD;
                f[i][j] = v;
                sum += v;
            }
            total[i] = sum % MOD;
        }
        return (int) total[n];
    }
}
