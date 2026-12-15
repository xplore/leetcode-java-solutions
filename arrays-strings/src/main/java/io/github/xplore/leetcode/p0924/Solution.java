package io.github.xplore.leetcode.p0924;

import java.util.*;
import java.math.*;

public class Solution {
    private int[] parent, size;

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    public int minMalwareSpread(int[][] graph, int[] initial) {
        int n = graph.length;
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) { parent[i] = i; size[i] = 1; }
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (graph[i][j] == 1) {
                    int a = find(i), b = find(j);
                    if (a != b) {
                        if (size[a] < size[b]) { int t = a; a = b; b = t; }
                        parent[b] = a;
                        size[a] += size[b];
                    }
                }
            }
        }
        int[] infected = new int[n];
        for (int v : initial) infected[find(v)]++;
        int best = Integer.MAX_VALUE, bestSave = -1;
        for (int v : initial) {
            int r = find(v);
            int save = infected[r] == 1 ? size[r] : 0;
            if (save > bestSave || (save == bestSave && v < best)) {
                bestSave = save;
                best = v;
            }
        }
        return best;
    }
}
