package io.github.xplore.leetcode.p1210;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int minimumMoves(int[][] grid) {
        int n = grid.length;
        int total = n * n * 2;
        int[] dist = new int[total];
        Arrays.fill(dist, -1);
        int[] queue = new int[total];
        int qh = 0, qt = 0;
        dist[0] = 0;
        queue[qt++] = 0;
        int target = ((n - 1) * n + (n - 2)) * 2;
        while (qh < qt) {
            int s = queue[qh++];
            if (s == target) return dist[s];
            int o = s & 1;
            int cell = s >> 1;
            int r = cell / n, c = cell % n;
            int d = dist[s] + 1;
            if (o == 0) {
                if (c + 2 < n && grid[r][c + 2] == 0) {
                    int t = (r * n + c + 1) * 2;
                    if (dist[t] < 0) { dist[t] = d; queue[qt++] = t; }
                }
                if (r + 1 < n && grid[r + 1][c] == 0 && grid[r + 1][c + 1] == 0) {
                    int t = ((r + 1) * n + c) * 2;
                    if (dist[t] < 0) { dist[t] = d; queue[qt++] = t; }
                    t = cell * 2 + 1;
                    if (dist[t] < 0) { dist[t] = d; queue[qt++] = t; }
                }
            } else {
                if (r + 2 < n && grid[r + 2][c] == 0) {
                    int t = ((r + 1) * n + c) * 2 + 1;
                    if (dist[t] < 0) { dist[t] = d; queue[qt++] = t; }
                }
                if (c + 1 < n && grid[r][c + 1] == 0 && grid[r + 1][c + 1] == 0) {
                    int t = (r * n + c + 1) * 2 + 1;
                    if (dist[t] < 0) { dist[t] = d; queue[qt++] = t; }
                    t = cell * 2;
                    if (dist[t] < 0) { dist[t] = d; queue[qt++] = t; }
                }
            }
        }
        return -1;
    }
}
