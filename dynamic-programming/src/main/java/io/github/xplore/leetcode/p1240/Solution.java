package io.github.xplore.leetcode.p1240;

import java.util.*;
import java.math.*;

public class Solution {
    private int best;

    public int tilingRectangle(int n, int m) {
        if (n > m) {
            int t = n;
            n = m;
            m = t;
        }
        if (n == m) {
            return 1;
        }
        best = n * m;
        dfs(new int[m], n, m, 0);
        return best;
    }

    private void dfs(int[] h, int n, int m, int cnt) {
        if (cnt >= best) {
            return;
        }
        int idx = 0;
        int minH = h[0];
        for (int i = 1; i < m; i++) {
            if (h[i] < minH) {
                minH = h[i];
                idx = i;
            }
        }
        if (minH == n) {
            best = cnt;
            return;
        }
        int len = 0;
        while (idx + len < m && h[idx + len] == minH) {
            len++;
        }
        int maxSide = Math.min(len, n - minH);
        for (int s = maxSide; s >= 1; s--) {
            for (int i = 0; i < s; i++) {
                h[idx + i] += s;
            }
            dfs(h, n, m, cnt + 1);
            for (int i = 0; i < s; i++) {
                h[idx + i] -= s;
            }
        }
    }
}
