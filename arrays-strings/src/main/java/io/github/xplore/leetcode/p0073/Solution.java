package io.github.xplore.leetcode.p0073;

import java.util.*;
import java.math.*;

// Approach: use the first row and first column as markers (O(1) extra space).
// A zero cell marks its row and column in the first row/column; a flag remembers if the first column itself must be zeroed.
// A second pass from the bottom-right zeroes the marked cells.
// Time: O(m*n), Space: O(1).
public class Solution {
    public void setZeroes(int[][] matrix) {
        // The first row's state lives in matrix[0][0]; the first column needs this separate flag.
        boolean firstColumn = false;
        for (int row = 0; row < matrix.length; row++) {
            if (matrix[row][0] == 0) firstColumn = true;
            for (int column = 1; column < matrix[0].length; column++) {
                // Mark the row and the column of a zero cell.
                if (matrix[row][column] == 0) {
                    matrix[row][0] = 0;
                    matrix[0][column] = 0;
                }
            }
        }
        // Reverse order keeps the markers intact until they are used.
        for (int row = matrix.length - 1; row >= 0; row--) {
            for (int column = matrix[0].length - 1; column >= 1; column--) {
                if (matrix[row][0] == 0 || matrix[0][column] == 0) matrix[row][column] = 0;
            }
            if (firstColumn) matrix[row][0] = 0;
        }
    }
}
