package io.github.xplore.leetcode.p1307;

import java.util.*;
import java.math.*;

// Approach: turn the equation into a weighted sum: each letter gets a coefficient (sum of place values on the left minus those of the result). Backtrack assigning distinct digits so the weighted sum is 0, pruning with a bound.
// Time: O(10!) worst case, Space: O(1).
import java.util.*;

public class Solution {
    private int[] coef;
    private int[] order;
    private boolean[] nonZero;
    private boolean[] used = new boolean[10];
    private int k;
    private long[] restMax;

    public boolean isSolvable(String[] words, String result) {
        // values[letter] = total place value of the letter (words positive, result negative).
        int[] values = new int[26];
        boolean[] present = new boolean[26];
        boolean[] lead = new boolean[26];
        for (String word : words) {
            if (word.length() > result.length()) return false;
            long position = 1;
            for (int index = word.length() - 1; index >= 0; index--) {
                int count = word.charAt(index) - 'A';
                values[count] += position;
                present[count] = true;
                position *= 10;
            }
            if (word.length() > 1) lead[word.charAt(0) - 'A'] = true;
        }
        long position = 1;
        for (int index = result.length() - 1; index >= 0; index--) {
            int count = result.charAt(index) - 'A';
            values[count] -= position;
            present[count] = true;
            position *= 10;
        }
        if (result.length() > 1) lead[result.charAt(0) - 'A'] = true;
        // Sort letters by largest coefficient first for better pruning.
        Integer[] idx = new Integer[26];
        int cnt = 0;
        for (int index = 0; index < 26; index++) if (present[index]) idx[cnt++] = index;
        if (cnt > 10) return false;
        Integer[] letters = Arrays.copyOf(idx, cnt);
        final int[] capturedValues = values;
        Arrays.sort(letters, (item, otherItem) -> Integer.compare(Math.abs(capturedValues[otherItem]), Math.abs(capturedValues[item])));
        k = cnt;
        coef = new int[cnt];
        nonZero = new boolean[cnt];
        for (int index = 0; index < cnt; index++) {
            coef[index] = values[letters[index]];
            nonZero[index] = lead[letters[index]];
        }
        // restMax[i] = largest magnitude the remaining letters could still contribute.
        restMax = new long[cnt + 1];
        for (int index = cnt - 1; index >= 0; index--) restMax[index] = restMax[index + 1] + 9L * Math.abs(coef[index]);
        return dfs(0, 0L);
    }

    private boolean dfs(int index, long sum) {
        if (index == k) return sum == 0;
        // Prune: the remaining letters cannot cancel the current sum.
        if (Math.abs(sum) > restMax[index]) return false;
        // Try each unused digit (no leading zero for the first letter of a word).
        for (int direction = nonZero[index] ? 1 : 0; direction <= 9; direction++) {
            if (used[direction]) continue;
            used[direction] = true;
            if (dfs(index + 1, sum + (long) coef[index] * direction)) {
                used[direction] = false;
                return true;
            }
            used[direction] = false;
        }
        return false;
    }
}
