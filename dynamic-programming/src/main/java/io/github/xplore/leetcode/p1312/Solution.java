package io.github.xplore.leetcode.p1312;

import java.util.*;
import java.math.*;

// Approach: the answer is length minus the longest palindromic subsequence; here computed directly as the minimum insertions DP over substrings, with a single rolling row.
// Time: O(n^2), Space: O(n).
public class Solution {
    public int minInsertions(String text) {
        int textLength = text.length();
        char[] chars = text.toCharArray();
        int[] memo = new int[textLength];
        for (int index = textLength - 2; index >= 0; index--) {
            // prevDiag holds the value for the inner substring (i+1, j-1).
            int prevDiag = 0;
            for (int textIndex = index + 1; textIndex < textLength; textIndex++) {
                int tmp = memo[textIndex];
                // Equal ends need no insertion.
                if (chars[index] == chars[textIndex]) {
                    memo[textIndex] = prevDiag;
                } else {
                    // Otherwise insert a matching character on one side.
                    memo[textIndex] = Math.min(memo[textIndex], memo[textIndex - 1]) + 1;
                }
                prevDiag = tmp;
            }
        }
        return textLength > 1 ? memo[textLength - 1] : 0;
    }
}
