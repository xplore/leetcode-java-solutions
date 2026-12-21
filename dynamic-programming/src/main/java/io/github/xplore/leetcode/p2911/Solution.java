package io.github.xplore.leetcode.p2911;

import java.util.*;
import java.math.*;

// Approach: precompute cost[start][end], the edits to make a substring semi-palindromic (try every proper divisor stride d and compare characters at the same offset mod d from both ends). Then DP over the number of parts.
// Time: O(n^3 log n) worst case, Space: O(n^2).
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {
    public int minimumChanges(String text, int limit) {
        int textLength = text.length();
        char[] chars = text.toCharArray();

        // divisors[len] = proper divisors d of len (candidate strides).
        List<List<Integer>> divisors = new ArrayList<>(textLength + 1);
        for (int length = 0; length <= textLength; length++) {
            divisors.add(new ArrayList<>());
        }

        for (int stride = 1; stride <= textLength / 2; stride++) {
            for (int length = 2 * stride; length <= textLength; length += stride) {
                divisors.get(length).add(stride);
            }
        }

        // cost[start][end] is the edit cost for s[start, end).
        int[][] cost = new int[textLength][textLength + 1];
        // Cost for every substring of length >= 2.
        for (int length = 2; length <= textLength; length++) {
            for (int start = 0; start + length <= textLength; start++) {
                int end = start + length;
                int best = length;

                // Try each stride; the best (fewest changes) wins.
                for (int stride : divisors.get(length)) {
                    int changes = 0;
                    // Each residue class mod stride must itself be a palindrome.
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
        // memo[parts][end]: min cost to split the first 'end' characters into 'parts' semi-palindromes.
        int[][] memo = new int[limit + 1][textLength + 1];
        int unreachable = textLength + 1;
        for (int[] row : memo) {
            Arrays.fill(row, unreachable);
        }
        memo[0][0] = 0;

        for (int parts = 1; parts <= limit; parts++) {
            for (int end = 2 * parts; end <= textLength; end++) {
                // Last part is text[start..end), at least 2 characters long.
                for (int start = 2 * (parts - 1); start <= end - 2; start++) {
                    memo[parts][end] = Math.min(
                        memo[parts][end],
                        memo[parts - 1][start] + cost[start][end]
                    );
                }
            }
        }

        return memo[limit][textLength];
    }
}
