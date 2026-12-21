package io.github.xplore.leetcode.p0363;

import java.util.*;
import java.math.*;

// Approach: fix a pair of rows (or columns, whichever is fewer), compress them into a 1-D array of sums,
// then use prefix sums in a TreeSet to find the largest subarray sum not exceeding k.
// Time: O(min(m,n)^2 * max(m,n) log max(m,n)), Space: O(max(m,n)).
import java.util.*;
public class Solution {
    public int maxSumSubmatrix(int[][] matrix, int maxSum) {
        int rows = matrix.length, columns = matrix[0].length;
        // Iterate over the shorter dimension to reduce work.
        boolean byRows = rows <= columns;
        int small = Math.min(rows, columns), large = Math.max(rows, columns);
        int best = Integer.MIN_VALUE;
        for (int start = 0; start < small; start++) {
            int[] sums = new int[large];
            for (int end = start; end < small; end++) {
                // Add row/column 'end' to the compressed array.
                for (int index = 0; index < large; index++) sums[index] += byRows ? matrix[end][index] : matrix[index][end];
                TreeSet<Integer> prefixes = new TreeSet<>();
                prefixes.add(0);
                int sum = 0;
                for (int value : sums) {
                    sum += value;
                    // Need the smallest earlier prefix >= sum - k, so that sum - prefix <= k is as large as possible.
                    Integer previous = prefixes.ceiling(sum - maxSum);
                    if (previous != null) best = Math.max(best, sum - previous);
                    // Cannot do better than exactly k.
                    if (best == maxSum) return maxSum;
                    prefixes.add(sum);
                }
            }
        }
        return best;
    }
}
