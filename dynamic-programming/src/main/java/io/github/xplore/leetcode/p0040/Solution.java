package io.github.xplore.leetcode.p0040;

import java.util.*;
import java.math.*;

// Approach: backtracking over sorted candidates where each number is used at most once.
// We move to the next index after choosing a number and skip equal neighbours at the same level to avoid duplicate combinations.
// Time: O(2^n), Space: O(n) recursion.
import java.util.*;
public class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        search(candidates, 0, target, new ArrayList<>(), result);
        return result;
    }
    private void search(int[] candidates, int start, int remaining,
                        List<Integer> path, List<List<Integer>> result) {
        // Exact sum reached: store a copy.
        if (remaining == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int index = start; index < candidates.length && candidates[index] <= remaining; index++) {
            // Skip duplicates at the same depth so each combination appears once.
            if (index > start && candidates[index] == candidates[index - 1]) continue;
            path.add(candidates[index]);
            // Next index: each candidate is used at most once.
            search(candidates, index + 1, remaining - candidates[index], path, result);
            // Backtrack.
            path.remove(path.size() - 1);
        }
    }
}
