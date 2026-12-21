package io.github.xplore.leetcode.p1368;

import java.util.*;
import java.math.*;

public class Solution {
    public int minCost(int[][] grid) {
        int m = grid.length, n = grid[0].length, N = m * n;
        int[] dist = new int[N];
        java.util.Arrays.fill(dist, Integer.MAX_VALUE);
        int[] dq = new int[8 * N + 8];
        int head = 4 * N + 4, tail = head;
        dq[tail++] = 0;
        dist[0] = 0;
        int[] dr = {0, 0, 1, -1}, dc = {1, -1, 0, 0};
        while (head < tail) {
            int u = dq[head++];
            int r = u / n, c = u % n;
            int du = dist[u];
            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d], nc = c + dc[d];
                if (nr < 0 || nc < 0 || nr >= m || nc >= n) continue;
                int w = grid[r][c] == d + 1 ? 0 : 1;
                int v = nr * n + nc;
                if (du + w < dist[v]) {
                    dist[v] = du + w;
                    if (w == 0) dq[--head] = v;
                    else dq[tail++] = v;
                }
            }
        }
        return dist[N - 1];
    }
}
