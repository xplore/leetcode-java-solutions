package io.github.xplore.leetcode.p0085;

import java.util.*;
import java.math.*;

// Approach: build a histogram of consecutive 1s per column row by row,
// then solve 'largest rectangle in histogram' with a monotonic stack for each row.
// Time: O(rows*columns), Space: O(columns).
public class Solution {
    public int maximalRectangle(char[][] matrix) {
        int columns = matrix[0].length;
        int[] heights = new int[columns];
        int[] stack = new int[columns];
        int best = 0;
        // Update the histogram heights for this row.
        for (char[] row : matrix) {
            for (int columnIndex = 0; columnIndex < columns; columnIndex++) {
                heights[columnIndex] = row[columnIndex] == '1' ? heights[columnIndex] + 1 : 0;
            }
            // Largest rectangle in the histogram using a stack of increasing heights (sentinel 0 at the end).
            int size = 0;
            for (int columnIndex = 0; columnIndex <= columns; columnIndex++) {
                int height = columnIndex == columns ? 0 : heights[columnIndex];
                // Pop taller bars; each popped bar's rectangle spans back to the new stack top.
                while (size > 0 && heights[stack[size - 1]] >= height) {
                    int removed = heights[stack[--size]];
                    int left = size == 0 ? -1 : stack[size - 1];
                    best = Math.max(best, removed * (columnIndex - left - 1));
                }
                if (columnIndex < columns) stack[size++] = columnIndex;
            }
        }
        return best;
    }
}
