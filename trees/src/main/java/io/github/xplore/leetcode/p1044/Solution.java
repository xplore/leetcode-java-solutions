package io.github.xplore.leetcode.p1044;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    private char[] c;
    private long[] h1, h2, p1, p2;
    private static final long M1 = 1000000007L, M2 = 998244353L;

    public String longestDupSubstring(String s) {
        int n = s.length();
        c = s.toCharArray();
        Random rnd = new Random();
        long b1 = 131 + rnd.nextInt(100000), b2 = 137 + rnd.nextInt(100000);
        h1 = new long[n + 1];
        h2 = new long[n + 1];
        p1 = new long[n + 1];
        p2 = new long[n + 1];
        p1[0] = 1;
        p2[0] = 1;
        for (int i = 0; i < n; i++) {
            h1[i + 1] = (h1[i] * b1 + c[i]) % M1;
            h2[i + 1] = (h2[i] * b2 + c[i]) % M2;
            p1[i + 1] = p1[i] * b1 % M1;
            p2[i + 1] = p2[i] * b2 % M2;
        }
        int lo = 1, hi = n - 1, start = -1, len = 0;
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;
            int pos = find(mid, n, s);
            if (pos >= 0) {
                start = pos;
                len = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return start < 0 ? "" : s.substring(start, start + len);
    }

    private int find(int len, int n, String s) {
        HashMap<Long, Integer> seen = new HashMap<>(n * 2);
        for (int i = 0; i + len <= n; i++) {
            long a = ((h1[i + len] - h1[i] * p1[len]) % M1 + M1) % M1;
            long b = ((h2[i + len] - h2[i] * p2[len]) % M2 + M2) % M2;
            long key = a * M2 + b;
            Integer j = seen.get(key);
            if (j == null) {
                seen.put(key, i);
            } else if (s.regionMatches(j, s, i, len)) {
                return i;
            }
        }
        return -1;
    }
}
