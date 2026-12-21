package io.github.xplore.leetcode.p0216;

import java.util.*;
import java.math.*;

// Approach: backtracking over digits 1-9 in increasing order, choosing k numbers that sum to n.
// A range check on the minimum/maximum achievable sum prunes hopeless branches.
// Time: O(C(9, k)), Space: O(k).
import java.util.*;
public class Solution {
    public List<List<Integer>> combinationSum3(int numberCount, int count) {
        List<List<Integer>> result = new ArrayList<>();
        build(1, numberCount, count, new ArrayList<>(numberCount), result);
        return result;
    }
    private void build(int start, int count, int remaining, List<Integer> path, List<List<Integer>> result) {
        // All numbers chosen: keep the combination only when the sum is exact.
        if (count == 0) {
            if (remaining == 0) result.add(new ArrayList<>(path));
            return;
        }
        // Prune if the smallest or largest possible sum cannot hit the remaining target.
        if (remaining < count * (2 * start + count - 1) / 2 || remaining > count * (19 - count) / 2) return;
        for (int value = start; value <= 10 - count && value <= remaining; value++) {
            path.add(value);
            build(value + 1, count - 1, remaining - value, path, result);
            path.remove(path.size() - 1);
        }
    }
}
