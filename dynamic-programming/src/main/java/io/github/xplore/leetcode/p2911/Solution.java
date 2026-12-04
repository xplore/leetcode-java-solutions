package io.github.xplore.leetcode.p2911;

import java.util.*;
import java.math.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {
    public int minimumChanges(String s, int k) {
        int n = s.length();
        char[] chars = s.toCharArray();

        List<List<Integer>> divisors = new ArrayList<>(n + 1);
        for (int length = 0; length <= n; length++) {
            divisors.add(new ArrayList<>());
        }

        for (int stride = 1; stride <= n / 2; stride++) {
            for (int length = 2 * stride; length <= n; length += stride) {
                divisors.get(length).add(stride);
            }
        }

        // cost[start][end] is the edit cost for s[start, end).
        int[][] cost = new int[n][n + 1];
        for (int length = 2; length <= n; length++) {
            for (int start = 0; start + length <= n; start++) {
                int end = start + length;
                int best = length;

                for (int stride : divisors.get(length)) {
                    int changes = 0;
                    for (int offset = 0; offset < stride; offset++) {
                        int left = start + offset;
                        int right = end - stride + offset;

                        while (left < right) {
                            if (chars[left] != chars[right]) {
                                changes++;
                            }
                            left += stride;
                            right -= stride;
                        }
                    }
                    best = Math.min(best, changes);
                }

                cost[start][end] = best;
            }
        }

        // dp[parts][end] covers the first end characters with exactly parts substrings.
        int[][] dp = new int[k + 1][n + 1];
        int unreachable = n + 1;
        for (int[] row : dp) {
            Arrays.fill(row, unreachable);
        }
        dp[0][0] = 0;

        for (int parts = 1; parts <= k; parts++) {
            for (int end = 2 * parts; end <= n; end++) {
                for (int start = 2 * (parts - 1); start <= end - 2; start++) {
                    dp[parts][end] = Math.min(
                        dp[parts][end],
                        dp[parts - 1][start] + cost[start][end]
                    );
                }
            }
        }

        return dp[k][n];
    }
}
