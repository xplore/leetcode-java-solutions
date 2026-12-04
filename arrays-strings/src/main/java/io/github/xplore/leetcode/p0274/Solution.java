package io.github.xplore.leetcode.p0274;

import java.util.*;
import java.math.*;

public class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int[] counts = new int[n + 1];
        for (int value : citations) counts[Math.min(value, n)]++;
        int papers = 0;
        for (int h = n; h >= 0; h--) {
            papers += counts[h];
            if (papers >= h) return h;
        }
        return 0;
    }
}
