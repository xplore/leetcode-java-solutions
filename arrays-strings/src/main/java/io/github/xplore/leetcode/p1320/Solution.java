package io.github.xplore.leetcode.p1320;

import java.util.*;
import java.math.*;

// Approach: DP over the position of the second finger (26 letters or 'not yet used'); the first finger is always on the previous letter. For each letter either the same finger moves or the other finger jumps to it.
// Time: O(27 * n), Space: O(27).
public class Solution {
    public int minimumDistance(String word) {
        final int INF = 1 << 28;
        // memo[j] = min distance with the other finger on j (26 = not placed).
        int[] memo = new int[27];
        int[] nextMemo = new int[27];
        java.util.Arrays.fill(memo, INF);
        int wordLength = word.length();
        int prev = word.charAt(0) - 'A';
        memo[26] = 0;
        for (int wordIndex = 1; wordIndex < wordLength; wordIndex++) {
            int count = word.charAt(wordIndex) - 'A';
            java.util.Arrays.fill(nextMemo, INF);
            // Cost of moving the finger that just typed.
            int dpc = dist(prev, count);
            for (int innerIndex = 0; innerIndex < 27; innerIndex++) {
                if (memo[innerIndex] >= INF) continue;
                // Same finger moves from the previous letter.
                // same finger moves prev -> c
                if (memo[innerIndex] + dpc < nextMemo[innerIndex]) nextMemo[innerIndex] = memo[innerIndex] + dpc;
                // Other finger moves to the new letter.
                // other finger (at j) moves to c; prev finger stays
                int cost = innerIndex == 26 ? 0 : dist(innerIndex, count);
                if (memo[innerIndex] + cost < nextMemo[prev]) nextMemo[prev] = memo[innerIndex] + cost;
            }
            int[] values = memo; memo = nextMemo; nextMemo = values;
            prev = count;
        }
        int ans = INF;
        for (int toNode : memo) ans = Math.min(ans, toNode);
        return ans;
    }

    private static int dist(int first, int second) {
        return Math.abs(first / 6 - second / 6) + Math.abs(first % 6 - second % 6);
    }
}
