package io.github.xplore.leetcode.p1001;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int[] gridIllumination(int n, int[][] lamps, int[][] queries) {
        Set<Long> on = new HashSet<>();
        Map<Integer, Integer> row = new HashMap<>(), col = new HashMap<>(), d1 = new HashMap<>(), d2 = new HashMap<>();
        for (int[] l : lamps) {
            if (on.add((long) l[0] * n + l[1])) {
                row.merge(l[0], 1, Integer::sum);
                col.merge(l[1], 1, Integer::sum);
                d1.merge(l[0] - l[1], 1, Integer::sum);
                d2.merge(l[0] + l[1], 1, Integer::sum);
            }
        }
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int r = queries[q][0], c = queries[q][1];
            if (row.containsKey(r) || col.containsKey(c) || d1.containsKey(r - c) || d2.containsKey(r + c)) {
                res[q] = 1;
            }
            for (int i = r - 1; i <= r + 1; i++) {
                for (int j = c - 1; j <= c + 1; j++) {
                    if (i < 0 || j < 0 || i >= n || j >= n) continue;
                    if (on.remove((long) i * n + j)) {
                        dec(row, i);
                        dec(col, j);
                        dec(d1, i - j);
                        dec(d2, i + j);
                    }
                }
            }
        }
        return res;
    }

    private void dec(Map<Integer, Integer> m, int key) {
        int v = m.get(key);
        if (v == 1) {
            m.remove(key);
        } else {
            m.put(key, v - 1);
        }
    }
}
