package io.github.xplore.leetcode.p1293;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int shortestPath(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        if (m == 1 && n == 1) {
            return 0;
        }
        if (k >= m + n - 2) {
            return m + n - 2;
        }
        int[][] best = new int[m][n];
        for (int[] r : best) {
            Arrays.fill(r, -1);
        }
        int[] q = new int[m * n * (k + 1) + 1];
        int h = 0;
        int t = 0;
        q[t++] = k;
        best[0][0] = k;
        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};
        int steps = 0;
        while (h < t) {
            steps++;
            int end = t;
            while (h < end) {
                int cur = q[h++];
                int rem = cur % (k + 1);
                int cell = cur / (k + 1);
                int r = cell / n;
                int c = cell % n;
                for (int d = 0; d < 4; d++) {
                    int nr = r + dr[d];
                    int nc = c + dc[d];
                    if (nr < 0 || nc < 0 || nr >= m || nc >= n) {
                        continue;
                    }
                    int nrem = rem - grid[nr][nc];
                    if (nrem < 0 || nrem <= best[nr][nc]) {
                        continue;
                    }
                    if (nr == m - 1 && nc == n - 1) {
                        return steps;
                    }
                    best[nr][nc] = nrem;
                    q[t++] = (nr * n + nc) * (k + 1) + nrem;
                }
            }
        }
        return -1;
    }
}
