package io.github.xplore.leetcode.p0847;

import java.util.*;
import java.math.*;

public class Solution {
    public int shortestPathLength(int[][] graph) {
        int n = graph.length;
        if (n == 1) return 0;
        int full = (1 << n) - 1;
        boolean[][] seen = new boolean[1 << n][n];
        int[] queue = new int[(1 << n) * n];
        int head = 0, tail = 0;
        for (int i = 0; i < n; i++) {
            seen[1 << i][i] = true;
            queue[tail++] = ((1 << i) << 4) | i;
        }
        int dist = 0;
        while (head < tail) {
            dist++;
            int end = tail;
            while (head < end) {
                int cur = queue[head++];
                int u = cur & 15, mask = cur >> 4;
                for (int v : graph[u]) {
                    int nm = mask | (1 << v);
                    if (nm == full) return dist;
                    if (!seen[nm][v]) {
                        seen[nm][v] = true;
                        queue[tail++] = (nm << 4) | v;
                    }
                }
            }
        }
        return -1;
    }
}
