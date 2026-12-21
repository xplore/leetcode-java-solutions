package io.github.xplore.leetcode.p0048;

import java.util.*;
import java.math.*;

// Approach: rotate 90 degrees clockwise = transpose the matrix, then reverse each row.
// Time: O(n^2), Space: O(1).
public class Solution {
    public void rotate(int[][] matrix) {
        int rowCount = matrix.length;
        // Transpose: swap matrix[row][column] with matrix[column][row].
        for (int row = 0; row < rowCount; row++) {
            for (int column = row + 1; column < rowCount; column++) {
                int value = matrix[row][column];
                matrix[row][column] = matrix[column][row];
                matrix[column][row] = value;
            }
        }
        // Reverse every row.
        for (int[] row : matrix) {
            for (int left = 0, right = rowCount - 1; left < right; left++, right--) {
                int value = row[left];
                row[left] = row[right];
                row[right] = value;
            }
        }
    }
}
