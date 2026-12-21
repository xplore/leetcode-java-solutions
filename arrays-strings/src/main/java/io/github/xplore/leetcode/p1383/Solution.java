package io.github.xplore.leetcode.p1383;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int maxPerformance(int n, int[] speed, int[] efficiency, int k) {
        long[] a = new long[n];
        for (int i = 0; i < n; i++) a[i] = ((long) efficiency[i] << 17) | speed[i];
        Arrays.sort(a);
        int[] heap = new int[k + 1];
        int size = 0;
        long sum = 0, best = 0;
        for (int i = n - 1; i >= 0; i--) {
            int sp = (int) (a[i] & 131071L);
            long eff = a[i] >> 17;
            if (size == k) {
                if (heap[0] >= sp) {
                    continue;
                }
                sum -= heap[0];
                heap[0] = sp;
                int p = 0;
                while (true) {
                    int l = 2 * p + 1, r = l + 1, s = p;
                    if (l < size && heap[l] < heap[s]) s = l;
                    if (r < size && heap[r] < heap[s]) s = r;
                    if (s == p) break;
                    int t = heap[p]; heap[p] = heap[s]; heap[s] = t;
                    p = s;
                }
            } else {
                int c = size++;
                heap[c] = sp;
                while (c > 0) {
                    int p = (c - 1) >> 1;
                    if (heap[p] <= heap[c]) break;
                    int t = heap[p]; heap[p] = heap[c]; heap[c] = t;
                    c = p;
                }
            }
            sum += sp;
            long perf = sum * eff;
            if (Long.compareUnsigned(perf, best) > 0) best = perf;
        }
        return (int) Long.remainderUnsigned(best, 1_000_000_007L);
    }
}
