package io.github.xplore.leetcode.p0200;

import java.util.*;
import java.math.*;

public class Solution {
    public int numIslands(char[][] grid) {
        int rows = grid.length, columns = grid[0].length, islands = 0;
        int[] queue = new int[rows * columns];
        int[] directions = {-1, 0, 1, 0, -1};
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                if (grid[r][c] != '1') continue;
                islands++;
                int head = 0, tail = 0;
                queue[tail++] = r * columns + c;
                grid[r][c] = '0';
                while (head < tail) {
                    int cell = queue[head++], row = cell / columns, column = cell % columns;
                    for (int d = 0; d < 4; d++) {
                        int nr = row + directions[d], nc = column + directions[d + 1];
                        if (nr >= 0 && nr < rows && nc >= 0 && nc < columns && grid[nr][nc] == '1') {
                            grid[nr][nc] = '0';
                            queue[tail++] = nr * columns + nc;
                        }
                    }
                }
            }
        }
        return islands;
    }
}
