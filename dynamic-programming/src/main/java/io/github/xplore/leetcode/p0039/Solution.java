package io.github.xplore.leetcode.p0039;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        search(candidates, 0, target, new ArrayList<>(), result);
        return result;
    }
    private void search(int[] candidates, int start, int remaining,
                        List<Integer> path, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i < candidates.length && candidates[i] <= remaining; i++) {
            path.add(candidates[i]);
            search(candidates, i, remaining - candidates[i], path, result);
            path.remove(path.size() - 1);
        }
    }
}
