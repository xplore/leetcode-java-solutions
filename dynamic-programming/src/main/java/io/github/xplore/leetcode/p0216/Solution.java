package io.github.xplore.leetcode.p0216;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result = new ArrayList<>();
        build(1, k, n, new ArrayList<>(k), result);
        return result;
    }
    private void build(int start, int count, int remaining, List<Integer> path, List<List<Integer>> result) {
        if (count == 0) {
            if (remaining == 0) result.add(new ArrayList<>(path));
            return;
        }
        if (remaining < count * (2 * start + count - 1) / 2 || remaining > count * (19 - count) / 2) return;
        for (int value = start; value <= 10 - count && value <= remaining; value++) {
            path.add(value);
            build(value + 1, count - 1, remaining - value, path, result);
            path.remove(path.size() - 1);
        }
    }
}
