package io.github.xplore.leetcode.p0077;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        build(n, k, 1, new ArrayList<>(k), result);
        return result;
    }
    private void build(int n, int remaining, int start, List<Integer> path, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int value = start; value <= n - remaining + 1; value++) {
            path.add(value);
            build(n, remaining - 1, value + 1, path, result);
            path.remove(path.size() - 1);
        }
    }
}
