package io.github.xplore.leetcode.p1278;

import java.util.*;
import java.math.*;

// Approach: cost[i][j] = changes needed to make s[i..j] a palindrome. Then DP over number of parts: memo[end] = min cost to split the prefix into the current number of parts.
// Time: O(n^2 * k), Space: O(n^2).
public class Solution {
    public int palindromePartition(String text, int limit) {
        int textLength = text.length();
        // cost[i][j]: edits to turn text[i..j] into a palindrome (reuse the inner substring).
        int[][] cost = new int[textLength][textLength];
        for (int len = 2; len <= textLength; len++) {
            for (int index = 0; index + len - 1 < textLength; index++) {
                int innerIndex = index + len - 1;
                cost[index][innerIndex] = (len > 2 ? cost[index + 1][innerIndex - 1] : 0) + (text.charAt(index) == text.charAt(innerIndex) ? 0 : 1);
            }
        }
        // One part: the whole prefix is a single palindrome.
        int inf = Integer.MAX_VALUE / 2;
        int[] memo = new int[textLength + 1];
        for (int textIndex = 1; textIndex <= textLength; textIndex++) {
            memo[textIndex] = cost[0][textIndex - 1];
        }
        // Add one more part at a time.
        for (int position = 2; position <= limit; position++) {
            int[] nextValues = new int[textLength + 1];
            java.util.Arrays.fill(nextValues, inf);
            for (int textIndex = position; textIndex <= textLength; textIndex++) {
                int second = inf;
                // Try every start of the last part.
                for (int innerIndex = position - 1; innerIndex < textIndex; innerIndex++) {
                    int toNode = memo[innerIndex] + cost[innerIndex][textIndex - 1];
                    if (toNode < second) {
                        second = toNode;
                    }
                }
                nextValues[textIndex] = second;
            }
            memo = nextValues;
        }
        return memo[textLength];
    }
}
