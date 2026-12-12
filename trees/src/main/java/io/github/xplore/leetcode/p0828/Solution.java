package io.github.xplore.leetcode.p0828;

import java.util.*;
import java.math.*;

public class Solution {
    public int uniqueLetterString(String s) {
        int n = s.length();
        int[] last = new int[26];
        int[] prev = new int[26];
        java.util.Arrays.fill(last, -1);
        java.util.Arrays.fill(prev, -1);
        long res = 0;
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'A';
            if (last[c] >= 0) {
                res += (long) (last[c] - prev[c]) * (i - last[c]);
            }
            prev[c] = last[c];
            last[c] = i;
        }
        for (int c = 0; c < 26; c++) {
            if (last[c] >= 0) {
                res += (long) (last[c] - prev[c]) * (n - last[c]);
            }
        }
        return (int) res;
    }
}
