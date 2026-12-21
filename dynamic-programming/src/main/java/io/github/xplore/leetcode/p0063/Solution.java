package io.github.xplore.leetcode.p0063;

import java.util.*;
import java.math.*;

// Approach: DP over a single row.
// paths[c] holds the number of ways to reach column c of the current row; cells with obstacles have 0 ways.
// Time: O(m*n), Space: O(n).
public class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int[] paths = new int[obstacleGrid[0].length];
        // One way to stand at the start.
        paths[0] = 1;
        for (int[] row : obstacleGrid) {
            for (int column = 0; column < paths.length; column++) {
                // Obstacle: no path goes through this cell.
                if (row[column] == 1) paths[column] = 0;
                // Otherwise ways = ways from above (already in paths[column]) + ways from the left.
                else if (column > 0) paths[column] += paths[column - 1];
            }
        }
        return paths[paths.length - 1];
    }
}
