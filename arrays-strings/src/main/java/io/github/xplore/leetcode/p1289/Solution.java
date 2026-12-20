package io.github.xplore.leetcode.p1289;

import java.util.*;
import java.math.*;

public class Solution {
    public int minFallingPathSum(int[][] grid) {
        int n = grid.length;
        if (n == 1) {
            return grid[0][0];
        }
        int min1 = 0;
        int min2 = 0;
        int idx = -1;
        for (int i = 0; i < n; i++) {
            int n1 = Integer.MAX_VALUE;
            int n2 = Integer.MAX_VALUE;
            int ni = -1;
            for (int j = 0; j < n; j++) {
                int v = grid[i][j] + (j == idx ? min2 : min1);
                if (v < n1) {
                    n2 = n1;
                    n1 = v;
                    ni = j;
                } else if (v < n2) {
                    n2 = v;
                }
            }
            min1 = n1;
            min2 = n2;
            idx = ni;
        }
        return min1;
    }
}
