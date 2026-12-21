package io.github.xplore.leetcode.p1377;

import java.util.*;
import java.math.*;

public class Solution {
    private int[] head, nxt, to;
    private int target;

    public double frogPosition(int n, int[][] edges, int t, int target) {
        this.target = target;
        head = new int[n + 1];
        java.util.Arrays.fill(head, -1);
        nxt = new int[2 * edges.length];
        to = new int[2 * edges.length];
        int k = 0;
        for (int[] e : edges) {
            to[k] = e[1]; nxt[k] = head[e[0]]; head[e[0]] = k++;
            to[k] = e[0]; nxt[k] = head[e[1]]; head[e[1]] = k++;
        }
        return dfs(1, 0, t);
    }

    private double dfs(int u, int parent, int t) {
        int children = 0;
        for (int e = head[u]; e != -1; e = nxt[e]) if (to[e] != parent) children++;
        if (t == 0 || children == 0) return u == target ? 1.0 : 0.0;
        for (int e = head[u]; e != -1; e = nxt[e]) {
            int v = to[e];
            if (v == parent) continue;
            double r = dfs(v, u, t - 1);
            if (r > 0) return r / children;
        }
        return 0.0;
    }
}
