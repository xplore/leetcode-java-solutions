package io.github.xplore.leetcode.p1388;

import java.util.*;
import java.math.*;

public class Solution {
    public int maxSizeSlices(int[] slices) {
        int n = slices.length, k = n / 3;
        return Math.max(solve(slices, 0, n - 2, k), solve(slices, 1, n - 1, k));
    }

    private int solve(int[] a, int from, int to, int k) {
        final int NEG = Integer.MIN_VALUE / 2;
        int[] p2 = new int[k + 1], p1 = new int[k + 1], cur = new int[k + 1];
        for (int j = 1; j <= k; j++) { p2[j] = NEG; p1[j] = NEG; }
        for (int i = from; i <= to; i++) {
            cur[0] = 0;
            for (int j = 1; j <= k; j++) {
                int take = p2[j - 1] + a[i];
                cur[j] = Math.max(p1[j], take);
            }
            int[] t = p2; p2 = p1; p1 = cur; cur = t;
        }
        return p1[k];
    }
}
