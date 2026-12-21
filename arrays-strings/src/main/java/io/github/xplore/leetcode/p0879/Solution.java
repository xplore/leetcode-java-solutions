package io.github.xplore.leetcode.p0879;

import java.util.*;
import java.math.*;

// Approach: knapsack DP over (members used, profit so far capped at minProfit), iterated backwards so each crime is used once.
// Time: O(crimes * n * minProfit), Space: O(n * minProfit).
public class Solution {
    public int profitableSchemes(int memberLimit, int minProfit, int[] group, int[] profit) {
        final int MOD = 1_000_000_007;
        int[][] memo = new int[memberLimit + 1][minProfit + 1];
        memo[0][0] = 1;
        for (int groupIndex = 0; groupIndex < group.length; groupIndex++) {
            int otherGroup = group[groupIndex], position = profit[groupIndex];
            // Iterate in reverse so each crime is counted at most once.
            for (int index = memberLimit; index >= otherGroup; index--) {
                for (int innerIndex = minProfit; innerIndex >= 0; innerIndex--) {
                    int toNode = memo[index - otherGroup][innerIndex];
                    if (toNode == 0) continue;
                    // Profit above the minimum is capped at minProfit.
                    int nextProfit = Math.min(minProfit, innerIndex + position);
                    int sum = memo[index][nextProfit] + toNode;
                    if (sum >= MOD) sum -= MOD;
                    memo[index][nextProfit] = sum;
                }
            }
        }
        long res = 0;
        for (int index = 0; index <= memberLimit; index++) res += memo[index][minProfit];
        return (int) (res % MOD);
    }
}
