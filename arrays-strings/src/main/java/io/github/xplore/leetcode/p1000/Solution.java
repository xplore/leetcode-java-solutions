package io.github.xplore.leetcode.p1000;

import java.util.*;
import java.math.*;

// Approach: interval DP. memo[i][j] = minimum cost to merge stones i..j into as few piles as possible.
// Split points step by k - 1; when (length - 1) is a multiple of k - 1 the piles merge into one at the cost of the interval sum.
// Time: O(n^3 / k), Space: O(n^2).
public class Solution {
    public int mergeStones(int[] stones, int groupSize) {
        int stonesLength = stones.length;
        // Merging into one pile is possible only if (n - 1) % (k - 1) == 0.
        if ((stonesLength - 1) % (groupSize - 1) != 0) {
            return -1;
        }
        int[] sum = new int[stonesLength + 1];
        for (int stonesIndex = 0; stonesIndex < stonesLength; stonesIndex++) {
            sum[stonesIndex + 1] = sum[stonesIndex] + stones[stonesIndex];
        }
        int[][] memo = new int[stonesLength][stonesLength];
        // Interval length from k up to n.
        for (int len = groupSize; len <= stonesLength; len++) {
            for (int index = 0; index + len <= stonesLength; index++) {
                int innerIndex = index + len - 1;
                int best = Integer.MAX_VALUE;
                // Split into two parts, stepping by k - 1.
                for (int middle = index; middle < innerIndex; middle += groupSize - 1) {
                    int toNode = memo[index][middle] + memo[middle + 1][innerIndex];
                    if (toNode < best) best = toNode;
                }
                // The interval collapses to one pile: pay for merging all stones.
                if ((len - 1) % (groupSize - 1) == 0) {
                    best += sum[innerIndex + 1] - sum[index];
                }
                memo[index][innerIndex] = best;
            }
        }
        return memo[0][stonesLength - 1];
    }
}
