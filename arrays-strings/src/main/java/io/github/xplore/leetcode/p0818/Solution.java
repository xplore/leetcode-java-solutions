package io.github.xplore.leetcode.p0818;

import java.util.*;
import java.math.*;

public class Solution {
    public int racecar(int target) {
        int[] dp = new int[target + 1];
        for (int t = 1; t <= target; t++) {
            int k = 32 - Integer.numberOfLeadingZeros(t);
            if (t == (1 << k) - 1) {
                dp[t] = k;
                continue;
            }
            int best = k + 1 + dp[(1 << k) - 1 - t];
            for (int j = 0; j < k - 1; j++) {
                int cand = (k - 1) + j + 2 + dp[t - (1 << (k - 1)) + (1 << j)];
                if (cand < best) best = cand;
            }
            dp[t] = best;
        }
        return dp[target];
    }
}
