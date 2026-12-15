package io.github.xplore.leetcode.p0913;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int catMouseGame(int[][] graph) {
        int n = graph.length;
        // state: mouse, cat, turn (0 mouse, 1 cat); result 0 unknown, 1 mouse win, 2 cat win
        int[][][] res = new int[n][n][2];
        int[][][] deg = new int[n][n][2];
        for (int m = 0; m < n; m++) {
            for (int c = 0; c < n; c++) {
                deg[m][c][0] = graph[m].length;
                int d = graph[c].length;
                for (int x : graph[c]) if (x == 0) { d--; break; }
                deg[m][c][1] = d;
            }
        }
        int[] queue = new int[n * n * 2];
        int qh = 0, qt = 0;
        for (int c = 1; c < n; c++) {
            for (int t = 0; t < 2; t++) {
                res[0][c][t] = 1;
                queue[qt++] = (0 * n + c) * 2 + t;
                res[c][c][t] = 2;
                queue[qt++] = (c * n + c) * 2 + t;
            }
        }
        while (qh < qt) {
            int s = queue[qh++];
            int t = s & 1, mc = s >> 1;
            int m = mc / n, c = mc % n;
            int r = res[m][c][t];
            if (t == 0) {
                // previous turn was cat's: cat moved from pc to c
                for (int pc : graph[c]) {
                    if (pc == 0 || res[m][pc][1] != 0) continue;
                    if (r == 2) {
                        res[m][pc][1] = 2;
                        queue[qt++] = (m * n + pc) * 2 + 1;
                    } else if (--deg[m][pc][1] == 0) {
                        res[m][pc][1] = 1;
                        queue[qt++] = (m * n + pc) * 2 + 1;
                    }
                }
            } else {
                for (int pm : graph[m]) {
                    if (res[pm][c][0] != 0) continue;
                    if (r == 1) {
                        res[pm][c][0] = 1;
                        queue[qt++] = (pm * n + c) * 2;
                    } else if (--deg[pm][c][0] == 0) {
                        res[pm][c][0] = 2;
                        queue[qt++] = (pm * n + c) * 2;
                    }
                }
            }
        }
        return res[1][2][0];
    }
}
