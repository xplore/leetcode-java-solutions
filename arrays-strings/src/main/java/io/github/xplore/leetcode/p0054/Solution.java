package io.github.xplore.leetcode.p0054;

import java.util.*;
import java.math.*;

// Approach: peel the matrix layer by layer using four boundaries (top, bottom, left, right).
// Time: O(m*n), Space: O(1) extra.
import java.util.*;
public class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int top = 0, bottom = matrix.length - 1, left = 0, right = matrix[0].length - 1;
        List<Integer> result = new ArrayList<>(matrix.length * matrix[0].length);
        while (top <= bottom && left <= right) {
            // Top row, left to right.
            for (int columnIndex = left; columnIndex <= right; columnIndex++) result.add(matrix[top][columnIndex]);
            top++;
            // Right column, top to bottom.
            for (int rowIndex = top; rowIndex <= bottom; rowIndex++) result.add(matrix[rowIndex][right]);
            right--;
            // Bottom row, right to left (if a row remains).
            if (top <= bottom) {
                for (int columnIndex = right; columnIndex >= left; columnIndex--) result.add(matrix[bottom][columnIndex]);
                bottom--;
            }
            // Left column, bottom to top (if a column remains).
            if (left <= right) {
                for (int rowIndex = bottom; rowIndex >= top; rowIndex--) result.add(matrix[rowIndex][left]);
                left++;
            }
        }
        return result;
    }
}
