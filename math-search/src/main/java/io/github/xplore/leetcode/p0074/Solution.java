package io.github.xplore.leetcode.p0074;

import java.util.*;
import java.math.*;

// Approach: treat the matrix as one sorted array of m*n elements and binary search it.
// Index k maps to row k / columns and column k % columns.
// Time: O(log(m*n)), Space: O(1).
public class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int columns = matrix[0].length;
        int left = 0, right = matrix.length * columns - 1;
        while (left <= right) {
            int middle = left + (right - left) / 2;
            // Convert the 1-D index back to a 2-D cell.
            int value = matrix[middle / columns][middle % columns];
            if (value == target) return true;
            if (value < target) left = middle + 1;
            else right = middle - 1;
        }
        return false;
    }
}
