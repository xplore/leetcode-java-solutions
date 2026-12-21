package io.github.xplore.leetcode.p0120;

import java.util.*;
import java.math.*;

// Approach: bottom-up DP in a single array.
// best[column] = minimum path sum from this cell down to the bottom.
// Time: O(n^2), Space: O(n).
import java.util.List;
public class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int[] best = new int[triangle.size() + 1];
        for (int row = triangle.size() - 1; row >= 0; row--) {
            List<Integer> values = triangle.get(row);
            for (int column = 0; column <= row; column++) {
                // Cell value plus the cheaper of the two cells below.
                best[column] = values.get(column) + Math.min(best[column], best[column + 1]);
            }
        }
        return best[0];
    }
}
