package io.github.xplore.leetcode.p0924;

import java.util.*;
import java.math.*;

// Approach: union-find to build components, then count infected nodes per component.
// Removing an initially infected node helps only if it is the only infected node in its component; choose the largest component, smallest index on ties.
// Time: O(n^2 alpha), Space: O(n).
public class Solution {
    private int[] parent, size;

    private int find(int node) {
        while (parent[node] != node) {
            parent[node] = parent[parent[node]];
            node = parent[node];
        }
        return node;
    }

    public int minMalwareSpread(int[][] graph, int[] initial) {
        int rowCount = graph.length;
        parent = new int[rowCount];
        size = new int[rowCount];
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) { parent[rowIndex] = rowIndex; size[rowIndex] = 1; }
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
            for (int innerIndex = rowIndex + 1; innerIndex < rowCount; innerIndex++) {
                if (graph[rowIndex][innerIndex] == 1) {
                    // Union connected nodes (by size).
                    int first = find(rowIndex), second = find(innerIndex);
                    if (first != second) {
                        if (size[first] < size[second]) { int target = first; first = second; second = target; }
                        parent[second] = first;
                        size[first] += size[second];
                    }
                }
            }
        }
        int[] infected = new int[rowCount];
        // Count how many initial nodes lie in each component.
        for (int toNode : initial) infected[find(toNode)]++;
        int best = Integer.MAX_VALUE, bestSave = -1;
        for (int toNode : initial) {
            int right = find(toNode);
            // Saved nodes = component size if this is its only infected node.
            int save = infected[right] == 1 ? size[right] : 0;
            if (save > bestSave || (save == bestSave && toNode < best)) {
                bestSave = save;
                best = toNode;
            }
        }
        return best;
    }
}
