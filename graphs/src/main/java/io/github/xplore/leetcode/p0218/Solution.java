package io.github.xplore.leetcode.p0218;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<List<Integer>> getSkyline(int[][] buildings) {
        List<List<Integer>> result = new ArrayList<>();
        PriorityQueue<int[]> active = new PriorityQueue<>((a, b) -> Integer.compare(b[2], a[2]));
        int index = 0;
        while (index < buildings.length || !active.isEmpty()) {
            int x;
            if (active.isEmpty() || (index < buildings.length && buildings[index][0] <= active.peek()[1])) {
                x = buildings[index][0];
                while (index < buildings.length && buildings[index][0] == x) active.add(buildings[index++]);
            } else {
                x = active.peek()[1];
            }
            while (!active.isEmpty() && active.peek()[1] <= x) active.remove();
            int height = active.isEmpty() ? 0 : active.peek()[2];
            if (result.isEmpty() || result.get(result.size() - 1).get(1) != height) {
                result.add(Arrays.asList(x, height));
            }
        }
        return result;
    }
}
