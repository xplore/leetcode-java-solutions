package io.github.xplore.leetcode.p0120;

import java.util.*;
import java.math.*;

import java.util.List;
public class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int[] best = new int[triangle.size() + 1];
        for (int row = triangle.size() - 1; row >= 0; row--) {
            List<Integer> values = triangle.get(row);
            for (int column = 0; column <= row; column++) {
                best[column] = values.get(column) + Math.min(best[column], best[column + 1]);
            }
        }
        return best[0];
    }
}
