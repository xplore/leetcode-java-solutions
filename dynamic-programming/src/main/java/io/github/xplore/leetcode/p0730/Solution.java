package io.github.xplore.leetcode.p0730;

import java.util.*;
import java.math.*;

// Approach: interval DP with next/previous occurrence indices of each letter (alphabet a-d).
// If the end letters differ use inclusion-exclusion; if equal, count palindromes inside twice and adjust for the same letter inside.
// Time: O(n^2), Space: O(n^2).
public class Solution {
    public int countPalindromicSubsequences(String text) {
        final int mod = 1_000_000_007;
        char[] chars = text.toCharArray();
        int charsLength = chars.length;
        int[] next = new int[charsLength], prev = new int[charsLength], last = new int[4];
        java.util.Arrays.fill(last, -1);
        // prev[i] / next[i] = the previous / next index with the same letter.
        for (int charsIndex = 0; charsIndex < charsLength; charsIndex++) { prev[charsIndex] = last[chars[charsIndex] - 'a']; last[chars[charsIndex] - 'a'] = charsIndex; }
        java.util.Arrays.fill(last, charsLength);
        for (int index = charsLength - 1; index >= 0; index--) { next[index] = last[chars[index] - 'a']; last[chars[index] - 'a'] = index; }
        int[][] memo = new int[charsLength][charsLength];
        for (int index = charsLength - 1; index >= 0; index--) {
            memo[index][index] = 1;
            for (int charsIndex = index + 1; charsIndex < charsLength; charsIndex++) {
                long value;
                // Different ends: inclusion-exclusion on the two sub-intervals.
                if (chars[index] != chars[charsIndex]) {
                    value = (long) memo[index + 1][charsIndex] + memo[index][charsIndex - 1] - memo[index + 1][charsIndex - 1];
                } else {
                    int inner = index + 1 <= charsIndex - 1 ? memo[index + 1][charsIndex - 1] : 0;
                    int low = next[index], high = prev[charsIndex];
                    // No same letter inside: inner * 2 plus the single letter and the double letter.
                    if (low > high) value = 2L * inner + 2;
                    // Exactly one same letter inside: one more (the single letter).
                    else if (low == high) value = 2L * inner + 1;
                    // Several: subtract the double counted ones.
                    else value = 2L * inner - (low + 1 <= high - 1 ? memo[low + 1][high - 1] : 0);
                }
                value %= mod;
                memo[index][charsIndex] = (int) (value < 0 ? value + mod : value);
            }
        }
        return memo[0][charsLength - 1];
    }
}
