package io.github.xplore.leetcode.p0664;

import java.util.*;
import java.math.*;

public class Solution { public int strangePrinter(String s) { char[] t = new char[s.length()]; int n = 0; for (int i = 0; i < s.length(); i++) { char c = s.charAt(i); if (n == 0 || t[n - 1] != c) t[n++] = c; } int[][] dp = new int[n + 2][n + 2]; for (int i = n - 1; i >= 0; i--) { dp[i][i] = 1; for (int j = i + 1; j < n; j++) { int v = dp[i + 1][j] + 1; for (int k = i + 1; k <= j; k++) { if (t[k] == t[i]) { int w = dp[i + 1][k - 1] + dp[k][j]; if (w < v) v = w; } } dp[i][j] = v; } } return n == 0 ? 0 : dp[0][n - 1]; } }
