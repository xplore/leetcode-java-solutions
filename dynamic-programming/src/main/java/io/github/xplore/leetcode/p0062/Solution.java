package io.github.xplore.leetcode.p0062;

import java.util.*;
import java.math.*;

// Approach: combinatorics.
// Any path has (m-1) downs and (n-1) rights in some order, so the answer is C(m+n-2, m-1), computed iteratively to avoid overflow.
// Time: O(min(m, n)), Space: O(1).
public class Solution {
    public int uniquePaths(int rowCount, int columnCount) {
        // Choose the smaller of the two counts to keep the loop short.
        int choose = Math.min(rowCount - 1, columnCount - 1);
        int steps = rowCount + columnCount - 2;
        long paths = 1;
        // Build C(steps, choose) incrementally; every intermediate value stays an exact integer.
        for (int index = 1; index <= choose; index++) paths = paths * (steps - choose + index) / index;
        return (int) paths;
    }
}
