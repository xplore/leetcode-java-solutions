package io.github.xplore.leetcode.p0980;

import java.util.*;
import java.math.*;

public class Solution {
    private int[][] g;
    private int rows, cols, total, result;

    public int uniquePathsIII(int[][] grid) {
        g = grid;
        rows = grid.length;
        cols = grid[0].length;
        int sr = 0, sc = 0;
        total = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (g[i][j] == 1) {
                    sr = i;
                    sc = j;
                }
                if (g[i][j] != -1) total++;
            }
        }
        result = 0;
        dfs(sr, sc, 1);
        return result;
    }

    private void dfs(int r, int c, int visited) {
        if (g[r][c] == 2) {
            if (visited == total) result++;
            return;
        }
        int old = g[r][c];
        g[r][c] = -1;
        if (r > 0 && g[r - 1][c] != -1) dfs(r - 1, c, visited + 1);
        if (r + 1 < rows && g[r + 1][c] != -1) dfs(r + 1, c, visited + 1);
        if (c > 0 && g[r][c - 1] != -1) dfs(r, c - 1, visited + 1);
        if (c + 1 < cols && g[r][c + 1] != -1) dfs(r, c + 1, visited + 1);
        g[r][c] = old;
    }
}
