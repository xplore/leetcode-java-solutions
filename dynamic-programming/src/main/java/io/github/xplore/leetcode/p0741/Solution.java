package io.github.xplore.leetcode.p0741;

import java.util.*;
import java.math.*;

// Approach: two people walk from start to end simultaneously; DP over the step number and the two rows (positions determined by step).
// Cherries shared by both are counted once.
// Time: O(n^3), Space: O(n^2).
public class Solution {
    public int cherryPickup(int[][] grid) {
        final int none = Integer.MIN_VALUE / 2;
        int rowCount = grid.length;
        int[][] memo = new int[rowCount][rowCount];
        for (int[] row : memo) java.util.Arrays.fill(row, none);
        memo[0][0] = grid[0][0];
        // target = total number of steps taken; a cell is (row, target - row).
        for (int target = 1; target <= 2 * rowCount - 2; target++) {
            int low = Math.max(0, target - rowCount + 1), high = Math.min(rowCount - 1, target);
            for (int firstRow = high; firstRow >= low; firstRow--) {
                for (int secondRow = high; secondRow >= firstRow; secondRow--) {
                    int first = grid[firstRow][target - firstRow], second = grid[secondRow][target - secondRow];
                    // Blocked cell.
                    if (first < 0 || second < 0) { memo[firstRow][secondRow] = none; continue; }
                    int prev = memo[firstRow][secondRow];
                    if (firstRow > 0) prev = Math.max(prev, memo[firstRow - 1][secondRow]);
                    if (secondRow > 0) prev = Math.max(prev, memo[firstRow][secondRow - 1]);
                    if (firstRow > 0 && secondRow > 0) prev = Math.max(prev, memo[firstRow - 1][secondRow - 1]);
                    // Best from the previous step; don't double count when both stand on the same cell.
                    memo[firstRow][secondRow] = prev < 0 ? none : prev + first + (firstRow == secondRow ? 0 : second);
                }
            }
        }
        return Math.max(0, memo[rowCount - 1][rowCount - 1]);
    }
}
