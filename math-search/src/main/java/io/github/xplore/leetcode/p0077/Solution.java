package io.github.xplore.leetcode.p0077;

import java.util.*;
import java.math.*;

// Approach: backtracking that picks numbers in increasing order.
// The loop bound stops early when there are not enough numbers left to complete a combination.
// Time: O(C(n, k) * k), Space: O(k).
import java.util.*;
public class Solution {
    public List<List<Integer>> combine(int totalNumbers, int chooseCount) {
        List<List<Integer>> result = new ArrayList<>();
        build(totalNumbers, chooseCount, 1, new ArrayList<>(chooseCount), result);
        return result;
    }
    private void build(int totalNumbers, int remaining, int start, List<Integer> path, List<List<Integer>> result) {
        // Combination is complete.
        if (remaining == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        // Upper bound leaves enough numbers to fill the remaining slots.
        for (int value = start; value <= totalNumbers - remaining + 1; value++) {
            path.add(value);
            build(totalNumbers, remaining - 1, value + 1, path, result);
            // Backtrack.
            path.remove(path.size() - 1);
        }
    }
}
