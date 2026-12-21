package io.github.xplore.leetcode.p1293;

import java.util.*;
import java.math.*;

// Approach: BFS on (cell, remaining eliminations); a state is only revisited if it has more eliminations left. If k is large enough, the Manhattan distance is the answer.
// Time: O(m*n*k), Space: O(m*n*k).
import java.util.*;

public class Solution {
    public int shortestPath(int[][] grid, int limit) {
        int rowCount = grid.length;
        int columnCount = grid[0].length;
        if (rowCount == 1 && columnCount == 1) {
            return 0;
        }
        // Enough eliminations to walk straight to the corner.
        if (limit >= rowCount + columnCount - 2) {
            return rowCount + columnCount - 2;
        }
        // best[r][c] = most eliminations left on arriving at this cell.
        int[][] best = new int[rowCount][columnCount];
        for (int[] values : best) {
            Arrays.fill(values, -1);
        }
        int[] values = new int[rowCount * columnCount * (limit + 1) + 1];
        int height = 0;
        int target = 0;
        values[target++] = limit;
        best[0][0] = limit;
        int[] rowOffsets = {1, -1, 0, 0};
        int[] columnOffsets = {0, 0, 1, -1};
        int steps = 0;
        // Each BFS layer is one more step.
        while (height < target) {
            steps++;
            int end = target;
            while (height < end) {
                int cur = values[height++];
                int rem = cur % (limit + 1);
                int cell = cur / (limit + 1);
                int row = cell / columnCount;
                int column = cell % columnCount;
                for (int direction = 0; direction < 4; direction++) {
                    int nextRow = row + rowOffsets[direction];
                    int nextColumn = column + columnOffsets[direction];
                    if (nextRow < 0 || nextColumn < 0 || nextRow >= rowCount || nextColumn >= columnCount) {
                        continue;
                    }
                    // Remaining eliminations after entering this cell (obstacles cost one).
                    int nrem = rem - grid[nextRow][nextColumn];
                    // Skip if out of eliminations or not better than before.
                    if (nrem < 0 || nrem <= best[nextRow][nextColumn]) {
                        continue;
                    }
                    // Reached the target.
                    if (nextRow == rowCount - 1 && nextColumn == columnCount - 1) {
                        return steps;
                    }
                    best[nextRow][nextColumn] = nrem;
                    values[target++] = (nextRow * columnCount + nextColumn) * (limit + 1) + nrem;
                }
            }
        }
        return -1;
    }
}
