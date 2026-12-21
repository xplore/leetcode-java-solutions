package io.github.xplore.leetcode.p1307;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    private int[] coef;
    private int[] order;
    private boolean[] nonZero;
    private boolean[] used = new boolean[10];
    private int k;
    private long[] restMax;

    public boolean isSolvable(String[] words, String result) {
        int[] w = new int[26];
        boolean[] present = new boolean[26];
        boolean[] lead = new boolean[26];
        for (String s : words) {
            if (s.length() > result.length()) return false;
            long p = 1;
            for (int i = s.length() - 1; i >= 0; i--) {
                int c = s.charAt(i) - 'A';
                w[c] += p;
                present[c] = true;
                p *= 10;
            }
            if (s.length() > 1) lead[s.charAt(0) - 'A'] = true;
        }
        long p = 1;
        for (int i = result.length() - 1; i >= 0; i--) {
            int c = result.charAt(i) - 'A';
            w[c] -= p;
            present[c] = true;
            p *= 10;
        }
        if (result.length() > 1) lead[result.charAt(0) - 'A'] = true;
        Integer[] idx = new Integer[26];
        int cnt = 0;
        for (int i = 0; i < 26; i++) if (present[i]) idx[cnt++] = i;
        if (cnt > 10) return false;
        Integer[] letters = Arrays.copyOf(idx, cnt);
        final int[] fw = w;
        Arrays.sort(letters, (x, y) -> Integer.compare(Math.abs(fw[y]), Math.abs(fw[x])));
        k = cnt;
        coef = new int[cnt];
        nonZero = new boolean[cnt];
        for (int i = 0; i < cnt; i++) {
            coef[i] = w[letters[i]];
            nonZero[i] = lead[letters[i]];
        }
        restMax = new long[cnt + 1];
        for (int i = cnt - 1; i >= 0; i--) restMax[i] = restMax[i + 1] + 9L * Math.abs(coef[i]);
        return dfs(0, 0L);
    }

    private boolean dfs(int i, long sum) {
        if (i == k) return sum == 0;
        if (Math.abs(sum) > restMax[i]) return false;
        for (int d = nonZero[i] ? 1 : 0; d <= 9; d++) {
            if (used[d]) continue;
            used[d] = true;
            if (dfs(i + 1, sum + (long) coef[i] * d)) {
                used[d] = false;
                return true;
            }
            used[d] = false;
        }
        return false;
    }
}
