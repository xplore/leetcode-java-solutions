package io.github.xplore.leetcode.p0778;

import java.util.*;
import java.math.*;

public class Solution {
    private int[] parent;

    public int swimInWater(int[][] grid) {
        int n = grid.length;
        int total = n * n;
        if (total == 1) {
            return grid[0][0];
        }
        int[] cellAt = new int[total];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                cellAt[grid[i][j]] = i * n + j;
            }
        }
        parent = new int[total];
        for (int i = 0; i < total; i++) {
            parent[i] = i;
        }
        boolean[] active = new boolean[total];
        int last = total - 1;
        for (int t = 0; t < total; t++) {
            int c = cellAt[t];
            active[c] = true;
            int r = c / n, col = c % n;
            if (r > 0 && active[c - n]) {
                union(c, c - n);
            }
            if (r < n - 1 && active[c + n]) {
                union(c, c + n);
            }
            if (col > 0 && active[c - 1]) {
                union(c, c - 1);
            }
            if (col < n - 1 && active[c + 1]) {
                union(c, c + 1);
            }
            if (active[0] && active[last] && find(0) == find(last)) {
                return t;
            }
        }
        return total - 1;
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        a = find(a);
        b = find(b);
        if (a != b) {
            parent[a] = b;
        }
    }
}
