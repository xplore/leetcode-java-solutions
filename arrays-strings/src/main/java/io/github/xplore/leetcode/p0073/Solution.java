package io.github.xplore.leetcode.p0073;

import java.util.*;
import java.math.*;

public class Solution {
    public void setZeroes(int[][] matrix) {
        boolean firstColumn = false;
        for (int row = 0; row < matrix.length; row++) {
            if (matrix[row][0] == 0) firstColumn = true;
            for (int column = 1; column < matrix[0].length; column++) {
                if (matrix[row][column] == 0) {
                    matrix[row][0] = 0;
                    matrix[0][column] = 0;
                }
            }
        }
        for (int row = matrix.length - 1; row >= 0; row--) {
            for (int column = matrix[0].length - 1; column >= 1; column--) {
                if (matrix[row][0] == 0 || matrix[0][column] == 0) matrix[row][column] = 0;
            }
            if (firstColumn) matrix[row][0] = 0;
        }
    }
}
