package io.github.xplore.leetcode.p1012;

import java.util.*;
import java.math.*;

// Approach: count numbers <= n with all distinct digits (digit DP with permutations), then subtract from n.
// Shorter lengths contribute 9 * P(9, len - 1); for the same length, walk the digits and add the choices that are smaller and unused.
// Time: O(d^2), Space: O(1).
public class Solution {
    public int numDupDigitsAtMostN(int limit) {
        char[] chars = Integer.toString(limit).toCharArray();
        int len = chars.length;
        int unique = 0;
        // All distinct-digit numbers with fewer digits than n.
        for (int leftIndex = 1; leftIndex < len; leftIndex++) {
            unique += 9 * perm(9, leftIndex - 1);
        }
        boolean[] seen = new boolean[10];
        boolean full = true;
        for (int index = 0; index < len; index++) {
            int digit = chars[index] - '0';
            // Choices for this digit that are smaller than n's digit (no leading zero) and unused.
            for (int direction = index == 0 ? 1 : 0; direction < digit; direction++) {
                if (!seen[direction]) {
                    unique += perm(9 - index, len - index - 1);
                }
            }
            // A repeated digit in n's own prefix: no more unique numbers of the same length from here.
            if (seen[digit]) {
                full = false;
                break;
            }
            seen[digit] = true;
        }
        // n itself has all distinct digits.
        if (full) {
            unique++;
        }
        return limit - unique;
    }

    // P(otherCount, right) = number of ways to arrange 'right' digits from the choices.
    private int perm(int choices, int right) {
        int res = 1;
        for (int index = 0; index < right; index++) {
            res *= choices - index;
        }
        return res;
    }
}
