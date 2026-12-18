package io.github.xplore.leetcode.p1187;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int makeArrayIncreasing(int[] arr1, int[] arr2) {
        Arrays.sort(arr2);
        int m = 0;
        for (int i = 0; i < arr2.length; i++) {
            if (i == 0 || arr2[i] != arr2[i - 1]) arr2[m++] = arr2[i];
        }
        int n = arr1.length;
        final int INF = Integer.MAX_VALUE;
        int[] dp = new int[n + 1];
        Arrays.fill(dp, INF);
        dp[0] = -1;
        int maxOps = 0;
        for (int i = 0; i < n; i++) {
            int x = arr1[i];
            int top = Math.min(i + 1, m);
            for (int k = Math.min(top, maxOps + 1); k >= 0; k--) {
                int best = INF;
                if (k <= maxOps && dp[k] != INF && x > dp[k]) best = x;
                if (k > 0 && dp[k - 1] != INF) {
                    int j = upper(arr2, m, dp[k - 1]);
                    if (j < m && arr2[j] < best) best = arr2[j];
                }
                dp[k] = best;
            }
            if (maxOps < top) maxOps = top;
        }
        for (int k = 0; k <= n; k++) if (dp[k] != INF) return k;
        return -1;
    }

    private int upper(int[] a, int m, int v) {
        int lo = 0, hi = m;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (a[mid] <= v) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }
}
