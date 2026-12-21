package io.github.xplore.leetcode.p1301;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int[] pathsWithMaxScore(List<String> board) {
        final int MOD = 1_000_000_007;
        int n = board.size();
        int[] best = new int[n + 1];
        int[] ways = new int[n + 1];
        int[] nbest = new int[n + 1];
        int[] nways = new int[n + 1];
        // rows processed from bottom to top; index j in [0..n-1], j == n is a sentinel
        java.util.Arrays.fill(best, -1);
        for (int i = n - 1; i >= 0; i--) {
            String row = board.get(i);
            nbest[n] = -1;
            nways[n] = 0;
            for (int j = n - 1; j >= 0; j--) {
                char c = row.charAt(j);
                if (c == 'X') {
                    nbest[j] = -1;
                    nways[j] = 0;
                    continue;
                }
                int b = -1;
                long w = 0;
                if (i == n - 1 && j == n - 1) {
                    b = 0;
                    w = 1;
                } else {
                    // candidates: down (best[j]), right (nbest[j+1]), diagonal (best[j+1])
                    int b1 = best[j], b2 = nbest[j + 1], b3 = best[j + 1];
                    if (i == n - 1) {
                        b1 = -1;
                        b3 = -1;
                    }
                    int m = Math.max(b1, Math.max(b2, b3));
                    if (m >= 0) {
                        b = m;
                        if (b1 == m) w += ways[j];
                        if (b2 == m) w += nways[j + 1];
                        if (b3 == m) w += ways[j + 1];
                        w %= MOD;
                        if (c != 'E') b += c - '0';
                    }
                }
                nbest[j] = b;
                nways[j] = (int) w;
            }
            int[] t = best; best = nbest; nbest = t;
            t = ways; ways = nways; nways = t;
        }
        if (best[0] < 0) return new int[]{0, 0};
        return new int[]{best[0], ways[0]};
    }
}
