package io.github.xplore.leetcode.p0928;

import java.util.*;
import java.math.*;

// Approach: union-find on the clean (non-infected) nodes only. For each clean component find which initial nodes touch it;
// it is saved only if exactly one initial node touches it. Choose the initial node saving the most nodes (smallest index on ties).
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
        boolean[] isInit = new boolean[rowCount];
        // Mark initially infected nodes.
        for (int toNode : initial) isInit[toNode] = true;
        parent = new int[rowCount];
        size = new int[rowCount];
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) { parent[rowIndex] = rowIndex; size[rowIndex] = 1; }
        // Union only clean nodes.
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
            if (isInit[rowIndex]) continue;
            for (int innerIndex = rowIndex + 1; innerIndex < rowCount; innerIndex++) {
                if (!isInit[innerIndex] && graph[rowIndex][innerIndex] == 1) {
                    int first = find(rowIndex), second = find(innerIndex);
                    if (first != second) {
                        if (size[first] < size[second]) { int target = first; first = second; second = target; }
                        parent[second] = first;
                        size[first] += size[second];
                    }
                }
            }
        }
        // owner[component] = the only infected node touching it, or -2 if several do.
        int[] owner = new int[rowCount];
        java.util.Arrays.fill(owner, -1);
        int[] save = new int[rowCount];
        for (int toNode : initial) {
            for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
                if (isInit[rowIndex] || graph[toNode][rowIndex] != 1) continue;
                int right = find(rowIndex);
                if (owner[right] == -2) continue;
                if (owner[right] == -1) owner[right] = toNode;
                else if (owner[right] != toNode) owner[right] = -2;
            }
        }
        // Add each component's size to its sole owner's saved count.
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
            if (!isInit[rowIndex] && find(rowIndex) == rowIndex && owner[rowIndex] >= 0) save[owner[rowIndex]] += size[rowIndex];
        }
        int best = rowCount, bestSave = -1;
        for (int toNode : initial) {
            if (save[toNode] > bestSave || (save[toNode] == bestSave && toNode < best)) {
                bestSave = save[toNode];
                best = toNode;
            }
        }
        return best;
    }
}
