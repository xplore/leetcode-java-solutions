package io.github.xplore.leetcode.p0827;

import java.util.*;
import java.math.*;

public class Solution {
    public int largestIsland(int[][] grid) {
        int n = grid.length;
        int[][] label = new int[n][n];
        int[] size = new int[n * n + 2];
        int[] stack = new int[n * n];
        int id = 1, best = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1 && label[i][j] == 0) {
                    int sp = 0, cnt = 0;
                    stack[sp++] = i * n + j;
                    label[i][j] = id;
                    while (sp > 0) {
                        int cur = stack[--sp];
                        cnt++;
                        int r = cur / n, c = cur % n;
                        if (r > 0 && grid[r - 1][c] == 1 && label[r - 1][c] == 0) {
                            label[r - 1][c] = id;
                            stack[sp++] = cur - n;
                        }
                        if (r < n - 1 && grid[r + 1][c] == 1 && label[r + 1][c] == 0) {
                            label[r + 1][c] = id;
                            stack[sp++] = cur + n;
                        }
                        if (c > 0 && grid[r][c - 1] == 1 && label[r][c - 1] == 0) {
                            label[r][c - 1] = id;
                            stack[sp++] = cur - 1;
                        }
                        if (c < n - 1 && grid[r][c + 1] == 1 && label[r][c + 1] == 0) {
                            label[r][c + 1] = id;
                            stack[sp++] = cur + 1;
                        }
                    }
                    size[id] = cnt;
                    if (cnt > best) best = cnt;
                    id++;
                }
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    int a = i > 0 ? label[i - 1][j] : 0;
                    int b = i < n - 1 ? label[i + 1][j] : 0;
                    int c = j > 0 ? label[i][j - 1] : 0;
                    int d = j < n - 1 ? label[i][j + 1] : 0;
                    int total = 1 + size[a];
                    if (b != a) total += size[b];
                    if (c != a && c != b) total += size[c];
                    if (d != a && d != b && d != c) total += size[d];
                    if (total > best) best = total;
                }
            }
        }
        return best;
    }
}
