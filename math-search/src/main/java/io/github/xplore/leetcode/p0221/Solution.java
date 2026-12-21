package io.github.xplore.leetcode.p0221;

import java.util.*;
import java.math.*;

// Approach: DP where size[column] = side of the largest square ending at this cell; single row kept.
// Time: O(m*n), Space: O(n).
public class Solution {
    public int maximalSquare(char[][] matrix) {
        int[] size = new int[matrix[0].length + 1];
        int best = 0;
        for (char[] row : matrix) {
            int diagonal = 0;
            for (int column = 1; column < size.length; column++) {
                int above = size[column];
                // A '1' extends the smallest of left, above and diagonal squares by one.
                size[column] = row[column - 1] == '1'
                        ? 1 + Math.min(diagonal, Math.min(above, size[column - 1])) : 0;
                best = Math.max(best, size[column]);
                diagonal = above;
            }
        }
        return best * best;
    }
}
