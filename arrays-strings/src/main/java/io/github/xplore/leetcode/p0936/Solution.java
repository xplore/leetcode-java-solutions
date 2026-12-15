package io.github.xplore.leetcode.p0936;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int[] movesToStamp(String stamp, String target) {
        int m = stamp.length(), n = target.length();
        char[] s = stamp.toCharArray(), t = target.toCharArray();
        boolean[] done = new boolean[n - m + 1];
        int[] order = new int[n];
        int cnt = 0, replaced = 0;
        boolean progress = true;
        while (progress && replaced < n) {
            progress = false;
            for (int i = 0; i <= n - m; i++) {
                if (done[i]) continue;
                int real = 0;
                boolean ok = true;
                for (int j = 0; j < m; j++) {
                    if (t[i + j] == '?') continue;
                    if (t[i + j] != s[j]) { ok = false; break; }
                    real++;
                }
                if (!ok || real == 0) continue;
                for (int j = 0; j < m; j++) t[i + j] = '?';
                done[i] = true;
                order[cnt++] = i;
                replaced += real;
                progress = true;
            }
        }
        if (replaced < n) return new int[0];
        int[] res = new int[cnt];
        for (int i = 0; i < cnt; i++) res[i] = order[cnt - 1 - i];
        return res;
    }
}
