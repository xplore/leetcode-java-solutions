package io.github.xplore.leetcode.p0310;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        if (n == 1) return Collections.singletonList(0);
        int[] degree = new int[n];
        List<List<Integer>> neighbors = new ArrayList<>(n);
        for (int i = 0; i < n; i++) neighbors.add(new ArrayList<>());
        for (int[] edge : edges) {
            neighbors.get(edge[0]).add(edge[1]);
            neighbors.get(edge[1]).add(edge[0]);
            degree[edge[0]]++;
            degree[edge[1]]++;
        }
        int[] queue = new int[n];
        int read = 0, write = 0;
        for (int i = 0; i < n; i++) if (degree[i] == 1) queue[write++] = i;
        int remaining = n;
        while (remaining > 2) {
            int end = write;
            remaining -= end - read;
            while (read < end) {
                int leaf = queue[read++];
                for (int neighbor : neighbors.get(leaf)) if (--degree[neighbor] == 1) queue[write++] = neighbor;
            }
        }
        List<Integer> result = new ArrayList<>(remaining);
        while (read < write) result.add(queue[read++]);
        return result;
    }
}
