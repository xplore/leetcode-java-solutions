package io.github.xplore.leetcode.p0132;

import java.util.*;
import java.math.*;

public class Solution {
    public int minCut(String s) {
        int n = s.length();
        int[] cuts = new int[n + 1];
        for (int i = 0; i <= n; i++) cuts[i] = i - 1;
        for (int center = 0; center < n; center++) {
            for (int left = center, right = center; left >= 0 && right < n
                    && s.charAt(left) == s.charAt(right); left--, right++) {
                cuts[right + 1] = Math.min(cuts[right + 1], cuts[left] + 1);
            }
            for (int left = center, right = center + 1; left >= 0 && right < n
                    && s.charAt(left) == s.charAt(right); left--, right++) {
                cuts[right + 1] = Math.min(cuts[right + 1], cuts[left] + 1);
            }
        }
        return cuts[n];
    }
}
