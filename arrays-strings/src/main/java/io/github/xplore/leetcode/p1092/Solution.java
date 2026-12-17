package io.github.xplore.leetcode.p1092;

import java.util.*;
import java.math.*;

public class Solution {
    public String shortestCommonSupersequence(String str1, String str2) {
        int n = str1.length(), m = str2.length();
        int[][] dp = new int[n + 1][m + 1];
        for (int i = n - 1; i >= 0; i--) {
            for (int j = m - 1; j >= 0; j--) {
                if (str1.charAt(i) == str2.charAt(j)) {
                    dp[i][j] = dp[i + 1][j + 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i + 1][j], dp[i][j + 1]);
                }
            }
        }
        StringBuilder sb = new StringBuilder(n + m - dp[0][0]);
        int i = 0, j = 0;
        while (i < n && j < m) {
            char x = str1.charAt(i), y = str2.charAt(j);
            if (x == y) {
                sb.append(x);
                i++;
                j++;
            } else if (dp[i + 1][j] >= dp[i][j + 1]) {
                sb.append(x);
                i++;
            } else {
                sb.append(y);
                j++;
            }
        }
        sb.append(str1, i, n);
        sb.append(str2, j, m);
        return sb.toString();
    }
}
