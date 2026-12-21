package io.github.xplore.leetcode.p1349;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int maxStudents(char[][] seats) {
        int m = seats.length, n = seats[0].length;
        int S = 1 << n;
        int[] pc = new int[S];
        for (int s = 1; s < S; s++) pc[s] = pc[s >> 1] + (s & 1);
        int[] dp = new int[S], nd = new int[S];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int i = 0; i < m; i++) {
            int ok = 0;
            for (int j = 0; j < n; j++) if (seats[i][j] == '.') ok |= 1 << j;
            Arrays.fill(nd, -1);
            for (int s = 0; s < S; s++) {
                if ((s & ~ok) != 0 || (s & (s >> 1)) != 0) continue;
                int best = -1;
                for (int p = 0; p < S; p++) {
                    if (dp[p] < 0 || dp[p] <= best) continue;
                    if ((s & (p >> 1)) != 0 || (s & (p << 1)) != 0) continue;
                    best = dp[p];
                }
                if (best >= 0) nd[s] = best + pc[s];
            }
            int[] t = dp; dp = nd; nd = t;
        }
        int r = 0;
        for (int v : dp) if (v > r) r = v;
        return r;
    }
}
