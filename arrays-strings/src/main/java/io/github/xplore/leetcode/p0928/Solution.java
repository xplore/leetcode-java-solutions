package io.github.xplore.leetcode.p0928;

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
        boolean[] isInit = new boolean[n];
        for (int v : initial) isInit[v] = true;
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) { parent[i] = i; size[i] = 1; }
        for (int i = 0; i < n; i++) {
            if (isInit[i]) continue;
            for (int j = i + 1; j < n; j++) {
                if (!isInit[j] && graph[i][j] == 1) {
                    int a = find(i), b = find(j);
                    if (a != b) {
                        if (size[a] < size[b]) { int t = a; a = b; b = t; }
                        parent[b] = a;
                        size[a] += size[b];
                    }
                }
            }
        }
        int[] owner = new int[n];
        java.util.Arrays.fill(owner, -1);
        int[] save = new int[n];
        for (int v : initial) {
            for (int u = 0; u < n; u++) {
                if (isInit[u] || graph[v][u] != 1) continue;
                int r = find(u);
                if (owner[r] == -2) continue;
                if (owner[r] == -1) owner[r] = v;
                else if (owner[r] != v) owner[r] = -2;
            }
        }
        for (int r = 0; r < n; r++) {
            if (!isInit[r] && find(r) == r && owner[r] >= 0) save[owner[r]] += size[r];
        }
        int best = n, bestSave = -1;
        for (int v : initial) {
            if (save[v] > bestSave || (save[v] == bestSave && v < best)) {
                bestSave = save[v];
                best = v;
            }
        }
        return best;
    }
}
