package io.github.xplore.leetcode.p1289;

import java.util.*;
import java.math.*;

// Approach: row by row, keep only the smallest and second-smallest path sums (and the column of the smallest) so a cell can pick the best from a different column.
// Time: O(n^2), Space: O(1).
public class Solution {
    public int minFallingPathSum(int[][] grid) {
        int rowCount = grid.length;
        if (rowCount == 1) {
            return grid[0][0];
        }
        // min1/min2 = best and second-best path sums so far; idx = column of min1.
        int min1 = 0;
        int min2 = 0;
        int idx = -1;
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
            int firstMinimum = Integer.MAX_VALUE;
            int secondMinimum = Integer.MAX_VALUE;
            int minimumIndex = -1;
            for (int innerIndex = 0; innerIndex < rowCount; innerIndex++) {
                // Avoid the column used by the best previous path.
                int toNode = grid[rowIndex][innerIndex] + (innerIndex == idx ? min2 : min1);
                if (toNode < firstMinimum) {
                    secondMinimum = firstMinimum;
                    firstMinimum = toNode;
                    minimumIndex = innerIndex;
                } else if (toNode < secondMinimum) {
                    secondMinimum = toNode;
                }
            }
            // Remember the two smallest values of this row.
            min1 = firstMinimum;
            min2 = secondMinimum;
            idx = minimumIndex;
        }
        return min1;
    }
}
