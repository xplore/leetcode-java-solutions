package io.github.xplore.leetcode.p1298;

import java.util.*;
import java.math.*;

public class Solution {
    public int maxCandies(int[] status, int[] candies, int[][] keys, int[][] containedBoxes, int[] initialBoxes) {
        int n = status.length;
        boolean[] have = new boolean[n];
        boolean[] used = new boolean[n];
        boolean[] open = new boolean[n];
        for (int i = 0; i < n; i++) {
            open[i] = status[i] == 1;
        }
        int[] q = new int[n];
        int h = 0;
        int t = 0;
        for (int b : initialBoxes) {
            have[b] = true;
        }
        for (int b : initialBoxes) {
            if (open[b] && !used[b]) {
                used[b] = true;
                q[t++] = b;
            }
        }
        int total = 0;
        while (h < t) {
            int b = q[h++];
            total += candies[b];
            for (int k : keys[b]) {
                open[k] = true;
                if (have[k] && !used[k]) {
                    used[k] = true;
                    q[t++] = k;
                }
            }
            for (int c : containedBoxes[b]) {
                have[c] = true;
                if (open[c] && !used[c]) {
                    used[c] = true;
                    q[t++] = c;
                }
            }
        }
        return total;
    }
}
