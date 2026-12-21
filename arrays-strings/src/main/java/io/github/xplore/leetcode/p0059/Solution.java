package io.github.xplore.leetcode.p0059;

import java.util.*;
import java.math.*;

// Approach: fill the matrix in a spiral using four shrinking boundaries.
// Time: O(n^2), Space: O(1) extra.
public class Solution {
    public int[][] generateMatrix(int size) {
        int[][] result = new int[size][size];
        int top = 0, bottom = size - 1, left = 0, right = size - 1, value = 1;
        while (top <= bottom && left <= right) {
            // Top row, left to right.
            for (int columnIndex = left; columnIndex <= right; columnIndex++) result[top][columnIndex] = value++;
            top++;
            // Right column, top to bottom.
            for (int rowIndex = top; rowIndex <= bottom; rowIndex++) result[rowIndex][right] = value++;
            right--;
            // Bottom row, right to left.
            if (top <= bottom) {
                for (int columnIndex = right; columnIndex >= left; columnIndex--) result[bottom][columnIndex] = value++;
                bottom--;
            }
            // Left column, bottom to top.
            if (left <= right) {
                for (int rowIndex = bottom; rowIndex >= top; rowIndex--) result[rowIndex][left] = value++;
                left++;
            }
        }
        return result;
    }
}
