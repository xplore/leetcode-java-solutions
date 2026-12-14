package io.github.xplore.leetcode.p0850;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    private int[] cnt;
    private long[] len;
    private int[] ys;

    public int rectangleArea(int[][] rectangles) {
        int n = rectangles.length;
        int[] yv = new int[2 * n];
        for (int i = 0; i < n; i++) {
            yv[2 * i] = rectangles[i][1];
            yv[2 * i + 1] = rectangles[i][3];
        }
        Arrays.sort(yv);
        int m = 0;
        for (int i = 0; i < yv.length; i++) if (i == 0 || yv[i] != yv[i - 1]) yv[m++] = yv[i];
        ys = Arrays.copyOf(yv, m);
        int[][] events = new int[2 * n][];
        for (int i = 0; i < n; i++) {
            int[] r = rectangles[i];
            events[2 * i] = new int[]{r[0], 1, r[1], r[3]};
            events[2 * i + 1] = new int[]{r[2], -1, r[1], r[3]};
        }
        Arrays.sort(events, (a, b) -> Integer.compare(a[0], b[0]));
        cnt = new int[4 * m];
        len = new long[4 * m];
        final long MOD = 1_000_000_007L;
        long area = 0;
        int prevX = events[0][0];
        for (int[] e : events) {
            area = (area + (len[1] % MOD) * (e[0] - prevX)) % MOD;
            prevX = e[0];
            int lo = Arrays.binarySearch(ys, e[2]);
            int hi = Arrays.binarySearch(ys, e[3]);
            update(1, 0, m - 1, lo, hi, e[1]);
        }
        return (int) area;
    }

    // segment i covers ys[i]..ys[i+1]; update elementary segments lo..hi-1
    private void update(int node, int l, int r, int lo, int hi, int v) {
        if (hi <= l || r + 1 <= lo) return;
        if (lo <= l && r + 1 <= hi) {
            cnt[node] += v;
        } else {
            int mid = (l + r) >>> 1;
            update(node * 2, l, mid, lo, hi, v);
            update(node * 2 + 1, mid + 1, r, lo, hi, v);
        }
        if (cnt[node] > 0) {
            len[node] = ys[Math.min(r + 1, ys.length - 1)] - ys[l];
        } else if (l == r) {
            len[node] = 0;
        } else {
            len[node] = len[node * 2] + len[node * 2 + 1];
        }
    }
}
