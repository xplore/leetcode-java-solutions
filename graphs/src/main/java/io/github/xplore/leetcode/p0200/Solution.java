package io.github.xplore.leetcode.p0200;

import java.util.*;
import java.math.*;

// Approach: scan the grid; at each unvisited land cell start a BFS that sinks the whole island.
// Time: O(m*n), Space: O(m*n).
public class Solution {
    public int numIslands(char[][] grid) {
        int rows = grid.length, columns = grid[0].length, islands = 0;
        int[] queue = new int[rows * columns];
        // Neighbour offsets as consecutive pairs: up, right, down, left.
        int[] directions = {-1, 0, 1, 0, -1};
        for (int rowIndex = 0; rowIndex < rows; rowIndex++) {
            for (int columnIndex = 0; columnIndex < columns; columnIndex++) {
                if (grid[rowIndex][columnIndex] != '1') continue;
                // New island found; flood-fill it.
                islands++;
                int head = 0, tail = 0;
                queue[tail++] = rowIndex * columns + columnIndex;
                grid[rowIndex][columnIndex] = '0';
                // BFS: mark cells as '0' when queued so they are not visited twice.
                while (head < tail) {
                    int cell = queue[head++], row = cell / columns, column = cell % columns;
                    for (int direction = 0; direction < 4; direction++) {
                        int nextRow = row + directions[direction], nextColumn = column + directions[direction + 1];
                        if (nextRow >= 0 && nextRow < rows && nextColumn >= 0 && nextColumn < columns && grid[nextRow][nextColumn] == '1') {
                            grid[nextRow][nextColumn] = '0';
                            queue[tail++] = nextRow * columns + nextColumn;
                        }
                    }
                }
            }
        }
        return islands;
    }
}
