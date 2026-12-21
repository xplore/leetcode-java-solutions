package io.github.xplore.leetcode.p0039;

import java.util.*;
import java.math.*;

// Approach: backtracking over sorted candidates.
// Each number may be reused, so the recursion restarts at the same index; we stop as soon as a candidate exceeds the remaining sum.
// Time: exponential in target/min(candidate), Space: O(target/min(candidate)) recursion depth.
import java.util.*;
public class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        // Sorting lets us break out early when a candidate is too large.
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        search(candidates, 0, target, new ArrayList<>(), result);
        return result;
    }
    private void search(int[] candidates, int start, int remaining,
                        List<Integer> path, List<List<Integer>> result) {
        // Exact sum reached: store a copy of the current combination.
        if (remaining == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        // Try each candidate that still fits.
        for (int index = start; index < candidates.length && candidates[index] <= remaining; index++) {
            path.add(candidates[index]);
            // Reuse the same index: a number may be chosen multiple times.
            search(candidates, index, remaining - candidates[index], path, result);
            // Backtrack: remove the last choice.
            path.remove(path.size() - 1);
        }
    }
}
