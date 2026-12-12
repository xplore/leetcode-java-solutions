package io.github.xplore.leetcode.p0803;

import java.util.*;
import java.math.*;

public class Solution {
    private int[] p, sz;

    private int find(int x) {
        while (p[x] != x) {
            p[x] = p[p[x]];
            x = p[x];
        }
        return x;
    }

    private void union(int a, int b) {
        a = find(a);
        b = find(b);
        if (a != b) {
            p[a] = b;
            sz[b] += sz[a];
        }
    }

    public int[] hitBricks(int[][] grid, int[][] hits) {
        int m = grid.length, n = grid[0].length, top = m * n;
        p = new int[top + 1];
        sz = new int[top + 1];
        for (int i = 0; i <= top; i++) {
            p[i] = i;
            sz[i] = 1;
        }
        int[][] g = new int[m][];
        for (int i = 0; i < m; i++) {
            g[i] = grid[i].clone();
        }
        for (int[] h : hits) {
            g[h[0]][h[1]]--;
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (g[i][j] == 1) {
                    int id = i * n + j;
                    if (i == 0) union(id, top);
                    if (i > 0 && g[i - 1][j] == 1) union(id, id - n);
                    if (j > 0 && g[i][j - 1] == 1) union(id, id - 1);
                }
            }
        }
        int[] res = new int[hits.length];
        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};
        for (int k = hits.length - 1; k >= 0; k--) {
            int r = hits[k][0], c = hits[k][1];
            g[r][c]++;
            if (g[r][c] != 1) {
                continue;
            }
            int before = sz[find(top)];
            int id = r * n + c;
            if (r == 0) union(id, top);
            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d], nc = c + dc[d];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n && g[nr][nc] == 1) {
                    union(id, nr * n + nc);
                }
            }
            int after = sz[find(top)];
            res[k] = Math.max(0, after - before - 1);
        }
        return res;
    }
}
