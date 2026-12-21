package io.github.xplore.leetcode.p1326;

import java.util.*;
import java.math.*;

public class Solution {
    public int minTaps(int n, int[] ranges) {
        int[] reach = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            int l = Math.max(0, i - ranges[i]);
            int r = Math.min(n, i + ranges[i]);
            if (r > reach[l]) reach[l] = r;
        }
        int taps = 0, curEnd = 0, far = 0;
        for (int i = 0; i <= n; i++) {
            if (i > far) return -1;
            if (i > curEnd) {
                taps++;
                curEnd = far;
            }
            if (reach[i] > far) far = reach[i];
            if (curEnd >= n) break;
        }
        if (curEnd < n) {
            if (far >= n) {
                taps++;
            } else {
                return -1;
            }
        }
        return taps;
    }
}
