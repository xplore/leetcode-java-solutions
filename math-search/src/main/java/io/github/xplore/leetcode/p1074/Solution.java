package io.github.xplore.leetcode.p1074;

import java.util.*;
import java.math.*;

// Approach: fix a pair of rows, collapse them into column sums, and count subarrays with the target sum using prefix sums in a hash map.
// Transpose first so the row pair loop is over the smaller dimension.
// Time: O(min(m,n)^2 * max(m,n)), Space: O(max(m,n)).
import java.util.*;

public class Solution {
    public int numSubmatrixSumTarget(int[][] matrix, int target) {
        int rowCount = matrix.length, columnCount = matrix[0].length;
        int[][] table = matrix;
        int rows = rowCount, cols = columnCount;
        // Transpose so there are fewer rows than columns.
        if (rowCount > columnCount) {
            table = new int[columnCount][rowCount];
            for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
                for (int columnIndex = 0; columnIndex < columnCount; columnIndex++) {
                    table[columnIndex][rowIndex] = matrix[rowIndex][columnIndex];
                }
            }
            rows = columnCount;
            cols = rowCount;
        }
        int ans = 0;
        int[] col = new int[cols];
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int index = 0; index < rows; index++) {
            Arrays.fill(col, 0);
            // Rows index..innerIndex: accumulate their column sums.
            for (int innerIndex = index; innerIndex < rows; innerIndex++) {
                map.clear();
                map.put(0, 1);
                int sum = 0;
                int[] row = table[innerIndex];
                for (int thirdIndex = 0; thirdIndex < cols; thirdIndex++) {
                    col[thirdIndex] += row[thirdIndex];
                    sum += col[thirdIndex];
                    // Number of earlier prefixes that make a subarray sum equal to target.
                    Integer number = map.get(sum - target);
                    if (number != null) {
                        ans += number;
                    }
                    map.merge(sum, 1, Integer::sum);
                }
            }
        }
        return ans;
    }
}
