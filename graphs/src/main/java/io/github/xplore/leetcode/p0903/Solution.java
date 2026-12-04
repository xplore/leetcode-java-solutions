package io.github.xplore.leetcode.p0903;

import java.util.*;
import java.math.*;

public class Solution { public int numPermsDISequence(String s) { final int M = 1000000007; int n = s.length(); int[] dp = new int[n + 2]; int[] nd = new int[n + 2]; dp[0] = 1; for (int i = 1; i <= n; i++) { if (s.charAt(i - 1) == 'I') { int sum = 0; for (int j = 0; j <= i; j++) { nd[j] = sum; if (j < i) { sum += dp[j]; if (sum >= M) sum -= M; } } } else { int sum = 0; for (int j = i; j >= 0; j--) { nd[j] = sum; if (j > 0) { sum += dp[j - 1]; if (sum >= M) sum -= M; } } } int[] t = dp; dp = nd; nd = t; } int r = 0; for (int j = 0; j <= n; j++) { r += dp[j]; if (r >= M) r -= M; } return r; } }
