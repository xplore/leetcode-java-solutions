package io.github.xplore.leetcode.p0329;

import java.util.*;
import java.math.*;

public class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        int rows = matrix.length, columns = matrix[0].length;
        byte[] degree = new byte[rows * columns];
        int[] queue = new int[rows * columns];
        int[] directions = {-1, 0, 1, 0, -1};
        int head = 0, tail = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                int cell = r * columns + c;
                for (int d = 0; d < 4; d++) {
                    int nr = r + directions[d], nc = c + directions[d + 1];
                    if (nr >= 0 && nr < rows && nc >= 0 && nc < columns
                            && matrix[nr][nc] > matrix[r][c]) degree[cell]++;
                }
                if (degree[cell] == 0) queue[tail++] = cell;
            }
        }
        int length = 0;
        while (head < tail) {
            int levelEnd = tail;
            length++;
            while (head < levelEnd) {
                int cell = queue[head++], r = cell / columns, c = cell % columns;
                for (int d = 0; d < 4; d++) {
                    int nr = r + directions[d], nc = c + directions[d + 1];
                    if (nr >= 0 && nr < rows && nc >= 0 && nc < columns
                            && matrix[nr][nc] < matrix[r][c] && --degree[nr * columns + nc] == 0) {
                        queue[tail++] = nr * columns + nc;
                    }
                }
            }
        }
        return length;
    }
}
