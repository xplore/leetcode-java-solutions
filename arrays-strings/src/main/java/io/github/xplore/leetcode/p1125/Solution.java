package io.github.xplore.leetcode.p1125;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int[] smallestSufficientTeam(String[] req_skills, List<List<String>> people) {
        int n = req_skills.length;
        HashMap<String, Integer> idx = new HashMap<>();
        for (int i = 0; i < n; i++) {
            idx.put(req_skills[i], i);
        }
        int p = people.size();
        int[] sk = new int[p];
        for (int i = 0; i < p; i++) {
            for (String s : people.get(i)) {
                Integer k = idx.get(s);
                if (k != null) {
                    sk[i] |= 1 << k;
                }
            }
        }
        int full = (1 << n) - 1;
        long[] dp = new long[full + 1];
        Arrays.fill(dp, -1L);
        dp[0] = 0;
        for (int mask = 0; mask < full; mask++) {
            if (dp[mask] < 0) {
                continue;
            }
            for (int i = 0; i < p; i++) {
                int nm = mask | sk[i];
                if (nm == mask) {
                    continue;
                }
                long t = dp[mask] | (1L << i);
                if (dp[nm] < 0 || Long.bitCount(t) < Long.bitCount(dp[nm])) {
                    dp[nm] = t;
                }
            }
        }
        long best = dp[full];
        int[] res = new int[Long.bitCount(best)];
        int k = 0;
        for (int i = 0; i < p; i++) {
            if ((best >> i & 1L) != 0) {
                res[k++] = i;
            }
        }
        return res;
    }
}
