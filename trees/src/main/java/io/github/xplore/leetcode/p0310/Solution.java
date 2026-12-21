package io.github.xplore.leetcode.p0310;

import java.util.*;
import java.math.*;

// Approach: peel off leaves layer by layer (like topological sort); the last one or two nodes left are the centers.
// Time: O(n), Space: O(n).
import java.util.*;
public class Solution {
    public List<Integer> findMinHeightTrees(int nodeCount, int[][] edges) {
        if (nodeCount == 1) return Collections.singletonList(0);
        int[] degree = new int[nodeCount];
        List<List<Integer>> neighbors = new ArrayList<>(nodeCount);
        for (int index = 0; index < nodeCount; index++) neighbors.add(new ArrayList<>());
        for (int[] edge : edges) {
            neighbors.get(edge[0]).add(edge[1]);
            neighbors.get(edge[1]).add(edge[0]);
            degree[edge[0]]++;
            degree[edge[1]]++;
        }
        int[] queue = new int[nodeCount];
        int read = 0, write = 0;
        // Start with all leaves (degree 1).
        for (int index = 0; index < nodeCount; index++) if (degree[index] == 1) queue[write++] = index;
        int remaining = nodeCount;
        // Remove leaves until at most two nodes remain.
        while (remaining > 2) {
            int end = write;
            remaining -= end - read;
            while (read < end) {
                int leaf = queue[read++];
                // Removing a leaf may turn a neighbour into a new leaf.
                for (int neighbor : neighbors.get(leaf)) if (--degree[neighbor] == 1) queue[write++] = neighbor;
            }
        }
        List<Integer> result = new ArrayList<>(remaining);
        while (read < write) result.add(queue[read++]);
        return result;
    }
}
