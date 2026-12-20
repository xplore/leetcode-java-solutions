package io.github.xplore.leetcode.p1255;

import java.util.*;
import java.math.*;

public class Solution {
    private int[][] cnt;
    private int[] val;
    private int[] avail = new int[26];
    private int best;

    public int maxScoreWords(String[] words, char[] letters, int[] score) {
        int n = words.length;
        cnt = new int[n][26];
        val = new int[n];
        for (char c : letters) {
            avail[c - 'a']++;
        }
        for (int i = 0; i < n; i++) {
            for (int k = 0; k < words[i].length(); k++) {
                int c = words[i].charAt(k) - 'a';
                cnt[i][c]++;
                val[i] += score[c];
            }
        }
        dfs(0, 0);
        return best;
    }

    private void dfs(int i, int cur) {
        if (cur > best) {
            best = cur;
        }
        if (i == val.length) {
            return;
        }
        for (int j = i; j < val.length; j++) {
            boolean ok = true;
            for (int c = 0; c < 26; c++) {
                if (cnt[j][c] > avail[c]) {
                    ok = false;
                    break;
                }
            }
            if (!ok) {
                continue;
            }
            for (int c = 0; c < 26; c++) {
                avail[c] -= cnt[j][c];
            }
            dfs(j + 1, cur + val[j]);
            for (int c = 0; c < 26; c++) {
                avail[c] += cnt[j][c];
            }
        }
    }
}
