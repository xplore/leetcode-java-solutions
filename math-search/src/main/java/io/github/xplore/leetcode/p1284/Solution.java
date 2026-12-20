package io.github.xplore.leetcode.p1284;

import java.util.*;
import java.math.*;

public class Solution {
    public int minFlips(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int cells = m * n;
        int[] flip = new int[cells];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int mask = 1 << (i * n + j);
                if (i > 0) {
                    mask |= 1 << ((i - 1) * n + j);
                }
                if (i + 1 < m) {
                    mask |= 1 << ((i + 1) * n + j);
                }
                if (j > 0) {
                    mask |= 1 << (i * n + j - 1);
                }
                if (j + 1 < n) {
                    mask |= 1 << (i * n + j + 1);
                }
                flip[i * n + j] = mask;
            }
        }
        int start = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 1) {
                    start |= 1 << (i * n + j);
                }
            }
        }
        if (start == 0) {
            return 0;
        }
        int total = 1 << cells;
        int[] dist = new int[total];
        java.util.Arrays.fill(dist, -1);
        int[] q = new int[total];
        int h = 0;
        int t = 0;
        q[t++] = start;
        dist[start] = 0;
        while (h < t) {
            int cur = q[h++];
            for (int c = 0; c < cells; c++) {
                int nx = cur ^ flip[c];
                if (dist[nx] < 0) {
                    dist[nx] = dist[cur] + 1;
                    if (nx == 0) {
                        return dist[nx];
                    }
                    q[t++] = nx;
                }
            }
        }
        return -1;
    }
}
