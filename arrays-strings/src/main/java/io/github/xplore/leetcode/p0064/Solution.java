package io.github.xplore.leetcode.p0064;

import java.util.*;
import java.math.*;

public class Solution {
    public int minPathSum(int[][] grid) {
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[0].length; column++) {
                if (row == 0 && column == 0) continue;
                int above = row == 0 ? Integer.MAX_VALUE : grid[row - 1][column];
                int left = column == 0 ? Integer.MAX_VALUE : grid[row][column - 1];
                grid[row][column] += Math.min(above, left);
            }
        }
        return grid[grid.length - 1][grid[0].length - 1];
    }
}
