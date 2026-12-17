package io.github.xplore.leetcode.p1074;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int numSubmatrixSumTarget(int[][] matrix, int target) {
        int m = matrix.length, n = matrix[0].length;
        int[][] a = matrix;
        int rows = m, cols = n;
        if (m > n) {
            a = new int[n][m];
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    a[j][i] = matrix[i][j];
                }
            }
            rows = n;
            cols = m;
        }
        int ans = 0;
        int[] col = new int[cols];
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < rows; i++) {
            Arrays.fill(col, 0);
            for (int j = i; j < rows; j++) {
                map.clear();
                map.put(0, 1);
                int sum = 0;
                int[] row = a[j];
                for (int k = 0; k < cols; k++) {
                    col[k] += row[k];
                    sum += col[k];
                    Integer v = map.get(sum - target);
                    if (v != null) {
                        ans += v;
                    }
                    map.merge(sum, 1, Integer::sum);
                }
            }
        }
        return ans;
    }
}
