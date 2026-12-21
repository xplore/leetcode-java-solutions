package io.github.xplore.leetcode.p0304;

import java.util.*;
import java.math.*;

// Approach: 2-D prefix sums; any rectangle sum is obtained by inclusion-exclusion of four prefix values.
// Time: O(m*n) build, O(1) per query, Space: O(m*n).
public class NumMatrix {
    private final int[][] prefix;
    public NumMatrix(int[][] matrix) {
        prefix = new int[matrix.length + 1][matrix[0].length + 1];
        for (int row = 1; row < prefix.length; row++) {
            int rowSum = 0;
            for (int column = 1; column < prefix[0].length; column++) {
                rowSum += matrix[row - 1][column - 1];
                // Sum of the rectangle from (0,0) to this cell.
                prefix[row][column] = prefix[row - 1][column] + rowSum;
            }
        }
    }
    public int sumRegion(int row1, int col1, int row2, int col2) {
        // Big rectangle - above - left + overlap counted twice.
        return prefix[row2 + 1][col2 + 1] - prefix[row1][col2 + 1]
                - prefix[row2 + 1][col1] + prefix[row1][col1];
    }
}
