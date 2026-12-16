package io.github.xplore.leetcode.p0943;

import java.util.*;
import java.math.*;

public class Solution {
    public String shortestSuperstring(String[] words) {
        int n = words.length;
        int[][] ov = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) continue;
                String a = words[i], b = words[j];
                int m = Math.min(a.length(), b.length());
                for (int k = m - 1; k > 0; k--) {
                    if (a.regionMatches(a.length() - k, b, 0, k)) {
                        ov[i][j] = k;
                        break;
                    }
                }
            }
        }
        int full = 1 << n;
        int[][] dp = new int[full][n];
        int[][] par = new int[full][n];
        for (int mask = 1; mask < full; mask++) {
            for (int j = 0; j < n; j++) {
                if ((mask & (1 << j)) == 0) continue;
                int prev = mask ^ (1 << j);
                if (prev == 0) {
                    dp[mask][j] = 0;
                    par[mask][j] = -1;
                    continue;
                }
                int best = -1, bi = -1;
                for (int i = 0; i < n; i++) {
                    if ((prev & (1 << i)) == 0) continue;
                    int v = dp[prev][i] + ov[i][j];
                    if (v > best) {
                        best = v;
                        bi = i;
                    }
                }
                dp[mask][j] = best;
                par[mask][j] = bi;
            }
        }
        int mask = full - 1, last = 0;
        for (int j = 1; j < n; j++) if (dp[mask][j] > dp[mask][last]) last = j;
        int[] order = new int[n];
        int idx = n - 1;
        while (last != -1) {
            order[idx--] = last;
            int p = par[mask][last];
            mask ^= (1 << last);
            last = p;
        }
        StringBuilder sb = new StringBuilder(words[order[0]]);
        for (int i = 1; i < n; i++) {
            sb.append(words[order[i]], ov[order[i - 1]][order[i]], words[order[i]].length());
        }
        return sb.toString();
    }
}
