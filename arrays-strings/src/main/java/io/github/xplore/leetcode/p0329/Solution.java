package io.github.xplore.leetcode.p0329;

import java.util.*;
import java.math.*;

// Approach: topological layering. Cells with no larger neighbour are 'sinks' (out-degree 0); peel them off level by level in BFS order.
// The number of levels is the length of the longest increasing path.
// Time: O(m*n), Space: O(m*n).
public class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        int rows = matrix.length, columns = matrix[0].length;
        // degree[cell] = number of strictly larger neighbours.
        byte[] degree = new byte[rows * columns];
        int[] queue = new int[rows * columns];
        int[] directions = {-1, 0, 1, 0, -1};
        int head = 0, tail = 0;
        // Count larger neighbours; cells with none start the queue.
        for (int rowIndex = 0; rowIndex < rows; rowIndex++) {
            for (int columnIndex = 0; columnIndex < columns; columnIndex++) {
                int cell = rowIndex * columns + columnIndex;
                for (int direction = 0; direction < 4; direction++) {
                    int nextRow = rowIndex + directions[direction], nextColumn = columnIndex + directions[direction + 1];
                    if (nextRow >= 0 && nextRow < rows && nextColumn >= 0 && nextColumn < columns
                            && matrix[nextRow][nextColumn] > matrix[rowIndex][columnIndex]) degree[cell]++;
                }
                if (degree[cell] == 0) queue[tail++] = cell;
            }
        }
        int length = 0;
        // Each outer iteration removes one layer and extends the path length by one.
        while (head < tail) {
            int levelEnd = tail;
            length++;
            while (head < levelEnd) {
                int cell = queue[head++], row = cell / columns, column = cell % columns;
                for (int direction = 0; direction < 4; direction++) {
                    // A smaller neighbour loses one dependency; when it hits zero it joins the next layer.
                    int nextRow = row + directions[direction], nextColumn = column + directions[direction + 1];
                    if (nextRow >= 0 && nextRow < rows && nextColumn >= 0 && nextColumn < columns
                            && matrix[nextRow][nextColumn] < matrix[row][column] && --degree[nextRow * columns + nextColumn] == 0) {
                        queue[tail++] = nextRow * columns + nextColumn;
                    }
                }
            }
        }
        return length;
    }
}
