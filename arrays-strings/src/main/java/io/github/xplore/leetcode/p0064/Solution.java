package io.github.xplore.leetcode.p0064;

import java.util.*;
import java.math.*;

// Approach: DP in place on the grid.
// Each cell stores the minimum path sum to reach it = its value + min(from above, from left).
// Time: O(m*n), Space: O(1).
public class Solution {
    public int minPathSum(int[][] grid) {
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[0].length; column++) {
                if (row == 0 && column == 0) continue;
                // Cost to reach the cell from above (unavailable in the first row).
                int above = row == 0 ? Integer.MAX_VALUE : grid[row - 1][column];
                // Cost to reach the cell from the left (unavailable in the first column).
                int left = column == 0 ? Integer.MAX_VALUE : grid[row][column - 1];
                // Accumulate the cheaper way in place.
                grid[row][column] += Math.min(above, left);
            }
        }
        return grid[grid.length - 1][grid[0].length - 1];
    }
}
