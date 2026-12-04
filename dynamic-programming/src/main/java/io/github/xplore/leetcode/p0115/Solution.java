package io.github.xplore.leetcode.p0115;

import java.util.*;
import java.math.*;

public class Solution {
    public int numDistinct(String s, String t) {
        if (t.length() > s.length()) return 0;
        int[] counts = new int[t.length() + 1];
        counts[t.length()] = 1;
        for (int i = s.length() - 1; i >= 0; i--) {
            for (int j = 0; j < t.length(); j++) {
                if (s.charAt(i) == t.charAt(j)) {
                    counts[j] = (int) Math.min(Integer.MAX_VALUE, (long) counts[j] + counts[j + 1]);
                }
            }
        }
        return counts[0];
    }
}
