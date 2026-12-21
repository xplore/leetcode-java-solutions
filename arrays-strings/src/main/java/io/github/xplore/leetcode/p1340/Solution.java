package io.github.xplore.leetcode.p1340;

import java.util.*;
import java.math.*;

public class Solution {
    public int maxJumps(int[] arr, int d) {
        int n = arr.length;
        int[] dp = new int[n];
        int[] stack = new int[n];
        // process via recursion-free memo: compute reach of each index using sorted order
        // Use monotonic stacks to find nearest strictly-greater on each side
        int[] left = new int[n];
        int[] right = new int[n];
        int top = 0;
        for (int i = 0; i < n; i++) {
            while (top > 0 && arr[stack[top - 1]] < arr[i]) top--;
            left[i] = top == 0 ? -1 : stack[top - 1];
            stack[top++] = i;
        }
        top = 0;
        for (int i = n - 1; i >= 0; i--) {
            while (top > 0 && arr[stack[top - 1]] < arr[i]) top--;
            right[i] = top == 0 ? n : stack[top - 1];
            stack[top++] = i;
        }
        // visit indices in increasing value order via counting on sorted copy
        long[] keys = new long[n];
        for (int i = 0; i < n; i++) keys[i] = ((long) arr[i] << 20) | i;
        java.util.Arrays.sort(keys);
        int ans = 1;
        for (int t = 0; t < n; t++) {
            int i = (int) (keys[t] & ((1 << 20) - 1));
            int best = 1;
            int lo = Math.max(left[i] + 1, i - d);
            for (int j = i - 1; j >= lo; j--) {
                if (dp[j] + 1 > best) best = dp[j] + 1;
            }
            int hi = Math.min(right[i] - 1, i + d);
            for (int j = i + 1; j <= hi; j++) {
                if (dp[j] + 1 > best) best = dp[j] + 1;
            }
            dp[i] = best;
            if (best > ans) ans = best;
        }
        return ans;
    }
}
