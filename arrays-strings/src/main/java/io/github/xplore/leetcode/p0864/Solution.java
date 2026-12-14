package io.github.xplore.leetcode.p0864;

import java.util.*;
import java.math.*;

public class Solution {
    public int shortestPathAllKeys(String[] grid) {
        int m = grid.length, n = grid[0].length();
        int sr = 0, sc = 0, keys = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                char c = grid[i].charAt(j);
                if (c == '@') { sr = i; sc = j; }
                else if (c >= 'a' && c <= 'f') keys = Math.max(keys, c - 'a' + 1);
            }
        }
        int full = (1 << keys) - 1;
        int states = 1 << keys;
        boolean[] seen = new boolean[m * n * states];
        int[] queue = new int[m * n * states];
        int head = 0, tail = 0;
        queue[tail++] = (sr * n + sc) * states;
        seen[(sr * n + sc) * states] = true;
        int[] dr = {1, -1, 0, 0}, dc = {0, 0, 1, -1};
        int steps = 0;
        while (head < tail) {
            for (int sz = tail - head; sz > 0; sz--) {
                int cur = queue[head++];
                int mask = cur % states, pos = cur / states;
                int r = pos / n, c = pos % n;
                if (mask == full) return steps;
                for (int d = 0; d < 4; d++) {
                    int nr = r + dr[d], nc = c + dc[d];
                    if (nr < 0 || nc < 0 || nr >= m || nc >= n) continue;
                    char ch = grid[nr].charAt(nc);
                    if (ch == '#') continue;
                    int nm = mask;
                    if (ch >= 'A' && ch <= 'F') {
                        if ((mask >> (ch - 'A') & 1) == 0) continue;
                    } else if (ch >= 'a' && ch <= 'f') {
                        nm |= 1 << (ch - 'a');
                    }
                    int ns = (nr * n + nc) * states + nm;
                    if (!seen[ns]) {
                        seen[ns] = true;
                        queue[tail++] = ns;
                    }
                }
            }
            steps++;
        }
        return -1;
    }
}
