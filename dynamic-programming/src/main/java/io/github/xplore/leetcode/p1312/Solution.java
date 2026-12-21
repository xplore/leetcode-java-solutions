package io.github.xplore.leetcode.p1312;

import java.util.*;
import java.math.*;

public class Solution {
    public int minInsertions(String s) {
        int n = s.length();
        char[] c = s.toCharArray();
        int[] dp = new int[n];
        for (int i = n - 2; i >= 0; i--) {
            int prevDiag = 0;
            for (int j = i + 1; j < n; j++) {
                int tmp = dp[j];
                if (c[i] == c[j]) {
                    dp[j] = prevDiag;
                } else {
                    dp[j] = Math.min(dp[j], dp[j - 1]) + 1;
                }
                prevDiag = tmp;
            }
        }
        return n > 1 ? dp[n - 1] : 0;
    }
}
