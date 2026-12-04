package io.github.xplore.leetcode.p0920;

import java.util.*;
import java.math.*;

public class Solution { public int numMusicPlaylists(int n, int goal, int k) { final long M = 1000000007L; long[] dp = new long[n + 1]; dp[0] = 1; for (int i = 1; i <= goal; i++) { for (int j = Math.min(i, n); j >= 1; j--) { dp[j] = (dp[j - 1] * (n - j + 1) + dp[j] * Math.max(j - k, 0)) % M; } dp[0] = 0; } return (int) dp[n]; } }
