package io.github.xplore.leetcode.p0980;

import java.util.*;
import java.math.*;

// Approach: backtracking DFS visiting every non-obstacle cell exactly once; count paths ending at the target after all cells are visited.
// Time: O(3^(m*n)), Space: O(m*n).
public class Solution {
    private int[][] g;
    private int rows, cols, total, result;

    public int uniquePathsIII(int[][] grid) {
        g = grid;
        rows = grid.length;
        cols = grid[0].length;
        int startRow = 0, startColumn = 0;
        total = 0;
        for (int index = 0; index < rows; index++) {
            for (int innerIndex = 0; innerIndex < cols; innerIndex++) {
                if (g[index][innerIndex] == 1) {
                    startRow = index;
                    startColumn = innerIndex;
                }
                // Count the walkable cells (including start and end).
                if (g[index][innerIndex] != -1) total++;
            }
        }
        result = 0;
        dfs(startRow, startColumn, 1);
        return result;
    }

    private void dfs(int row, int column, int visited) {
        // Reached the end: valid only if every cell was visited.
        if (g[row][column] == 2) {
            if (visited == total) result++;
            return;
        }
        int old = g[row][column];
        // Mark visited, try four directions, then restore.
        g[row][column] = -1;
        if (row > 0 && g[row - 1][column] != -1) dfs(row - 1, column, visited + 1);
        if (row + 1 < rows && g[row + 1][column] != -1) dfs(row + 1, column, visited + 1);
        if (column > 0 && g[row][column - 1] != -1) dfs(row, column - 1, visited + 1);
        if (column + 1 < cols && g[row][column + 1] != -1) dfs(row, column + 1, visited + 1);
        g[row][column] = old;
    }
}
