package io.github.xplore.leetcode.p0363;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public int maxSumSubmatrix(int[][] matrix, int k) {
        int rows = matrix.length, columns = matrix[0].length;
        boolean byRows = rows <= columns;
        int small = Math.min(rows, columns), large = Math.max(rows, columns);
        int best = Integer.MIN_VALUE;
        for (int start = 0; start < small; start++) {
            int[] sums = new int[large];
            for (int end = start; end < small; end++) {
                for (int i = 0; i < large; i++) sums[i] += byRows ? matrix[end][i] : matrix[i][end];
                TreeSet<Integer> prefixes = new TreeSet<>();
                prefixes.add(0);
                int sum = 0;
                for (int value : sums) {
                    sum += value;
                    Integer previous = prefixes.ceiling(sum - k);
                    if (previous != null) best = Math.max(best, sum - previous);
                    if (best == k) return k;
                    prefixes.add(sum);
                }
            }
        }
        return best;
    }
}
