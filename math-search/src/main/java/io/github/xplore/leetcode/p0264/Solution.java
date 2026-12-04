package io.github.xplore.leetcode.p0264;

import java.util.*;
import java.math.*;

public class Solution {
    public int nthUglyNumber(int n) {
        int[] values = new int[n];
        values[0] = 1;
        int two = 0, three = 0, five = 0;
        for (int i = 1; i < n; i++) {
            long a = 2L * values[two], b = 3L * values[three], c = 5L * values[five];
            long next = Math.min(a, Math.min(b, c));
            values[i] = (int) next;
            if (next == a) two++;
            if (next == b) three++;
            if (next == c) five++;
        }
        return values[n - 1];
    }
}
