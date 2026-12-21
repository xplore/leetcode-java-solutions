package io.github.xplore.leetcode.p1316;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int distinctEchoSubstrings(String text) {
        int n = text.length();
        final long M1 = 1_000_000_007L, M2 = 998_244_353L, B = 131;
        long[] h1 = new long[n + 1], h2 = new long[n + 1], p1 = new long[n + 1], p2 = new long[n + 1];
        p1[0] = p2[0] = 1;
        for (int i = 0; i < n; i++) {
            int c = text.charAt(i) - 'a' + 1;
            h1[i + 1] = (h1[i] * B + c) % M1;
            h2[i + 1] = (h2[i] * B + c) % M2;
            p1[i + 1] = p1[i] * B % M1;
            p2[i + 1] = p2[i] * B % M2;
        }
        int ans = 0;
        HashSet<Long> seen = new HashSet<>();
        for (int len = 1; len * 2 <= n; len++) {
            seen.clear();
            int run = 0;
            for (int i = 0; i + len < n; i++) {
                if (text.charAt(i) == text.charAt(i + len)) run++;
                else run = 0;
                if (run >= len) {
                    int start = i - len + 1;
                    int end = start + len;
                    long a = ((h1[end] - h1[start] * p1[len]) % M1 + M1) % M1;
                    long b = ((h2[end] - h2[start] * p2[len]) % M2 + M2) % M2;
                    seen.add(a * M2 + b);
                }
            }
            ans += seen.size();
        }
        return ans;
    }
}
