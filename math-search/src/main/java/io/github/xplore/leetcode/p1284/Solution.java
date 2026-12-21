package io.github.xplore.leetcode.p1284;

import java.util.*;
import java.math.*;

// Approach: BFS over bitmask states of the whole grid. Each flip toggles a cell and its neighbours (precomputed as a mask); search from the start state to 0.
// Time: O(2^(m*n) * m*n), Space: O(2^(m*n)).
public class Solution {
    public int minFlips(int[][] mat) {
        int rowCount = mat.length;
        int columnCount = mat[0].length;
        int cells = rowCount * columnCount;
        // flip[c] = mask of the cell and its in-grid neighbours.
        int[] flip = new int[cells];
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
            for (int columnIndex = 0; columnIndex < columnCount; columnIndex++) {
                int mask = 1 << (rowIndex * columnCount + columnIndex);
                if (rowIndex > 0) {
                    mask |= 1 << ((rowIndex - 1) * columnCount + columnIndex);
                }
                if (rowIndex + 1 < rowCount) {
                    mask |= 1 << ((rowIndex + 1) * columnCount + columnIndex);
                }
                if (columnIndex > 0) {
                    mask |= 1 << (rowIndex * columnCount + columnIndex - 1);
                }
                if (columnIndex + 1 < columnCount) {
                    mask |= 1 << (rowIndex * columnCount + columnIndex + 1);
                }
                flip[rowIndex * columnCount + columnIndex] = mask;
            }
        }
        // Encode the matrix as a bitmask.
        int start = 0;
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
            for (int columnIndex = 0; columnIndex < columnCount; columnIndex++) {
                if (mat[rowIndex][columnIndex] == 1) {
                    start |= 1 << (rowIndex * columnCount + columnIndex);
                }
            }
        }
        if (start == 0) {
            return 0;
        }
        // BFS over all possible matrices; dist = fewest flips.
        int total = 1 << cells;
        int[] dist = new int[total];
        java.util.Arrays.fill(dist, -1);
        int[] values = new int[total];
        int height = 0;
        int target = 0;
        values[target++] = start;
        dist[start] = 0;
        while (height < target) {
            int cur = values[height++];
            for (int columnIndex = 0; columnIndex < cells; columnIndex++) {
                // Apply each possible flip.
                int nextState = cur ^ flip[columnIndex];
                if (dist[nextState] < 0) {
                    dist[nextState] = dist[cur] + 1;
                    if (nextState == 0) {
                        return dist[nextState];
                    }
                    values[target++] = nextState;
                }
            }
        }
        return -1;
    }
}
