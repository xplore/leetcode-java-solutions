package io.github.xplore.leetcode.p0059;

import java.util.*;
import java.math.*;

public class Solution {
    public int[][] generateMatrix(int n) {
        int[][] result = new int[n][n];
        int top = 0, bottom = n - 1, left = 0, right = n - 1, value = 1;
        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) result[top][c] = value++;
            top++;
            for (int r = top; r <= bottom; r++) result[r][right] = value++;
            right--;
            if (top <= bottom) {
                for (int c = right; c >= left; c--) result[bottom][c] = value++;
                bottom--;
            }
            if (left <= right) {
                for (int r = bottom; r >= top; r--) result[r][left] = value++;
                left++;
            }
        }
        return result;
    }
}
