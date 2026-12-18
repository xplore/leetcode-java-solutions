package io.github.xplore.leetcode.p1157;

import java.util.*;
import java.math.*;

import java.util.*;

public class MajorityChecker {
    private final int size;
    private final int[] cand;
    private final int[] cnt;
    private final int[] startIdx;
    private final int[] pos;
    private final int max;

    public MajorityChecker(int[] arr) {
        int n = arr.length;
        int sz = 1;
        while (sz < n) sz <<= 1;
        size = sz;
        cand = new int[2 * sz];
        cnt = new int[2 * sz];
        int m = 0;
        for (int v : arr) if (v > m) m = v;
        max = m;
        startIdx = new int[m + 2];
        for (int v : arr) startIdx[v + 1]++;
        for (int i = 0; i <= m; i++) startIdx[i + 1] += startIdx[i];
        pos = new int[n];
        int[] fill = new int[m + 1];
        for (int i = 0; i < n; i++) {
            int v = arr[i];
            pos[startIdx[v] + fill[v]++] = i;
            cand[sz + i] = v;
            cnt[sz + i] = 1;
        }
        for (int i = sz - 1; i >= 1; i--) {
            int l = 2 * i, r = l + 1;
            if (cand[l] == cand[r]) {
                cand[i] = cand[l];
                cnt[i] = cnt[l] + cnt[r];
            } else if (cnt[l] >= cnt[r]) {
                cand[i] = cand[l];
                cnt[i] = cnt[l] - cnt[r];
            } else {
                cand[i] = cand[r];
                cnt[i] = cnt[r] - cnt[l];
            }
        }
    }

    public int query(int left, int right, int threshold) {
        int c = 0, k = 0;
        int lo = left + size, hi = right + size + 1;
        while (lo < hi) {
            if ((lo & 1) == 1) {
                int nc = cand[lo], nk = cnt[lo];
                lo++;
                if (nc == c) k += nk;
                else if (k >= nk) k -= nk;
                else { c = nc; k = nk - k; }
            }
            if ((hi & 1) == 1) {
                hi--;
                int nc = cand[hi], nk = cnt[hi];
                if (nc == c) k += nk;
                else if (k >= nk) k -= nk;
                else { c = nc; k = nk - k; }
            }
            lo >>= 1;
            hi >>= 1;
        }
        if (k == 0 || c > max) return -1;
        int s = startIdx[c], e = startIdx[c + 1];
        int a = lowerBound(s, e, left);
        int b = lowerBound(s, e, right + 1);
        return b - a >= threshold ? c : -1;
    }

    private int lowerBound(int s, int e, int x) {
        while (s < e) {
            int mid = (s + e) >>> 1;
            if (pos[mid] < x) s = mid + 1;
            else e = mid;
        }
        return s;
    }
}
