package io.github.xplore.leetcode.p0956;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int tallestBillboard(int[] rods) {
        int sum = 0;
        for (int r : rods) sum += r;
        int half = sum / 2;
        int[] dp = new int[half + 1];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        int[] tmp = new int[half + 1];
        for (int r : rods) {
            System.arraycopy(dp, 0, tmp, 0, half + 1);
            for (int d = 0; d <= half; d++) {
                if (dp[d] < 0) continue;
                int taller = dp[d];
                if (d + r <= half && tmp[d + r] < taller + r) tmp[d + r] = taller + r;
                if (r <= d) {
                    if (tmp[d - r] < taller) tmp[d - r] = taller;
                } else {
                    int nd = r - d;
                    if (nd <= half && tmp[nd] < taller - d + r) tmp[nd] = taller - d + r;
                }
            }
            int[] t = dp;
            dp = tmp;
            tmp = t;
        }
        return dp[0];
    }
}
