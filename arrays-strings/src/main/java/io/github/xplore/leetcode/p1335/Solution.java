package io.github.xplore.leetcode.p1335;

import java.util.*;
import java.math.*;

// Approach: DP by day: memo[i] = min total difficulty to schedule the first i jobs in the current number of days; the last day takes jobs j..i-1 and costs their maximum.
// Time: O(d * n^2), Space: O(n).
public class Solution {
    public int minDifficulty(int[] jobDifficulty, int distance) {
        int jobDifficultyLength = jobDifficulty.length;
        // Not enough jobs for the days.
        if (jobDifficultyLength < distance) return -1;
        final int INF = 1 << 29;
        int[] memo = new int[jobDifficultyLength + 1];
        int[] nextMemo = new int[jobDifficultyLength + 1];
        java.util.Arrays.fill(memo, INF);
        memo[0] = 0;
        // Process day by day.
        for (int day = 1; day <= distance; day++) {
            java.util.Arrays.fill(nextMemo, INF);
            for (int jobDifficultyIndex = day; jobDifficultyIndex <= jobDifficultyLength; jobDifficultyIndex++) {
                int maximum = 0;
                int best = INF;
                // Last day covers jobs j..i-1; extend backwards tracking the hardest job.
                // last day covers jobs j..i-1
                for (int innerIndex = jobDifficultyIndex - 1; innerIndex >= day - 1; innerIndex--) {
                    if (jobDifficulty[innerIndex] > maximum) maximum = jobDifficulty[innerIndex];
                    int toNode = memo[innerIndex] + maximum;
                    if (toNode < best) best = toNode;
                }
                nextMemo[jobDifficultyIndex] = best;
            }
            // Swap the rolling arrays.
            int[] values = memo; memo = nextMemo; nextMemo = values;
        }
        return memo[jobDifficultyLength];
    }
}
