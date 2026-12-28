package io.github.xplore.leetcode.p1547;

import java.util.*;
import java.math.*;

// Approach: Interval DP over sorted cut positions (with both stick ends added), accelerated with Knuth optimization.
// The best split point is monotone: bestSplit[left][right-1] <= bestSplit[left][right] <= bestSplit[left+1][right].
// Time: O(m^2) where m = cuts.length, Space: O(m^2)
import java.util.Arrays;

public class Solution {
    public int minCost(int n, int[] cuts) {
        int stickLength = n;
        int[] cutPositions = cuts;

        // Build sorted boundary list: 0, sorted cuts, stickLength
        int boundaryCount = cutPositions.length + 2;
        int[] boundaries = new int[boundaryCount];
        System.arraycopy(cutPositions, 0, boundaries, 1, cutPositions.length);
        boundaries[boundaryCount - 1] = stickLength;
        Arrays.sort(boundaries);

        // minCostTable[left][right] = min cost to fully cut the piece between boundaries left and right
        int[][] minCostTable = new int[boundaryCount][boundaryCount];
        int[][] bestSplit = new int[boundaryCount][boundaryCount];

        // Base case: pieces spanning exactly one cut have a single possible split
        for (int left = 0; left + 2 < boundaryCount; left++) {
            int right = left + 2;
            bestSplit[left][right] = left + 1;
            minCostTable[left][right] = boundaries[right] - boundaries[left];
        }

        // Grow piece width and search split points only within the Knuth range
        for (int width = 3; width < boundaryCount; width++) {
            for (int left = 0; left + width < boundaryCount; left++) {
                int right = left + width;
                int pieceLength = boundaries[right] - boundaries[left];
                int lowSplit = bestSplit[left][right - 1];
                int highSplit = bestSplit[left + 1][right];
                int bestCost = Integer.MAX_VALUE;
                int chosenSplit = lowSplit;
                for (int split = lowSplit; split <= highSplit; split++) {
                    int candidateCost = minCostTable[left][split] + minCostTable[split][right];
                    if (candidateCost < bestCost) {
                        bestCost = candidateCost;
                        chosenSplit = split;
                    }
                }
                minCostTable[left][right] = bestCost + pieceLength;
                bestSplit[left][right] = chosenSplit;
            }
        }

        // Answer covers the whole stick
        return minCostTable[0][boundaryCount - 1];
    }
}
