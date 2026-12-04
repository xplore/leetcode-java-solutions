package io.github.xplore.leetcode.p0085;

import java.util.*;
import java.math.*;

public class Solution {
    public int maximalRectangle(char[][] matrix) {
        int columns = matrix[0].length;
        int[] heights = new int[columns];
        int[] stack = new int[columns];
        int best = 0;
        for (char[] row : matrix) {
            for (int c = 0; c < columns; c++) {
                heights[c] = row[c] == '1' ? heights[c] + 1 : 0;
            }
            int size = 0;
            for (int c = 0; c <= columns; c++) {
                int height = c == columns ? 0 : heights[c];
                while (size > 0 && heights[stack[size - 1]] >= height) {
                    int removed = heights[stack[--size]];
                    int left = size == 0 ? -1 : stack[size - 1];
                    best = Math.max(best, removed * (c - left - 1));
                }
                if (c < columns) stack[size++] = c;
            }
        }
        return best;
    }
}
