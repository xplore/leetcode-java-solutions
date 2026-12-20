package io.github.xplore.leetcode.p1263;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int minPushBox(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int sp = 0;
        int bp = 0;
        int tp = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                char c = grid[i][j];
                if (c == 'S') {
                    sp = i * n + j;
                } else if (c == 'B') {
                    bp = i * n + j;
                } else if (c == 'T') {
                    tp = i * n + j;
                }
            }
        }
        int cells = m * n;
        int[] dist = new int[cells * cells];
        Arrays.fill(dist, Integer.MAX_VALUE);
        int cap = dist.length * 2 + 4;
        int[] dq = new int[cap];
        int head = cap / 2;
        int tail = head;
        int start = bp * cells + sp;
        dist[start] = 0;
        dq[tail++] = start;
        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};
        boolean[] done = new boolean[dist.length];
        while (head < tail) {
            int cur = dq[head++];
            if (done[cur]) {
                continue;
            }
            done[cur] = true;
            int b = cur / cells;
            int p = cur % cells;
            int d = dist[cur];
            if (b == tp) {
                return d;
            }
            int pr = p / n;
            int pc = p % n;
            for (int k = 0; k < 4; k++) {
                int nr = pr + dr[k];
                int nc = pc + dc[k];
                if (nr < 0 || nc < 0 || nr >= m || nc >= n || grid[nr][nc] == '#') {
                    continue;
                }
                int np = nr * n + nc;
                if (np == b) {
                    int br = nr + dr[k];
                    int bc = nc + dc[k];
                    if (br < 0 || bc < 0 || br >= m || bc >= n || grid[br][bc] == '#') {
                        continue;
                    }
                    int ns = (br * n + bc) * cells + np;
                    if (dist[ns] > d + 1) {
                        dist[ns] = d + 1;
                        dq[tail++] = ns;
                    }
                } else {
                    int ns = b * cells + np;
                    if (dist[ns] > d) {
                        dist[ns] = d;
                        dq[--head] = ns;
                    }
                }
            }
        }
        return -1;
    }
}
