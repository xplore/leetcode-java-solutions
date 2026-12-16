package io.github.xplore.leetcode.p1032;

import java.util.*;
import java.math.*;

public class StreamChecker {
    private final int[][] next;
    private final boolean[] end;
    private int nodes = 1;
    private final char[] buf;
    private int len = 0;
    private final int maxLen;

    public StreamChecker(String[] words) {
        int total = 1, m = 0;
        for (String w : words) {
            total += w.length();
            if (w.length() > m) m = w.length();
        }
        maxLen = m;
        buf = new char[m];
        next = new int[total][26];
        end = new boolean[total];
        for (String w : words) {
            int cur = 0;
            for (int i = w.length() - 1; i >= 0; i--) {
                int c = w.charAt(i) - 'a';
                if (next[cur][c] == 0) {
                    next[cur][c] = nodes++;
                }
                cur = next[cur][c];
            }
            end[cur] = true;
        }
    }

    public boolean query(char letter) {
        buf[len % maxLen] = letter;
        len++;
        int cur = 0;
        int limit = Math.min(len, maxLen);
        for (int k = 0; k < limit; k++) {
            int c = buf[((len - 1 - k) % maxLen + maxLen) % maxLen] - 'a';
            cur = next[cur][c];
            if (cur == 0) return false;
            if (end[cur]) return true;
        }
        return false;
    }
}
