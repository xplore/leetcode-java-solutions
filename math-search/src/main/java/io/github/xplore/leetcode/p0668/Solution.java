package io.github.xplore.leetcode.p0668;

import java.util.*;
import java.math.*;

public class Solution { public int findKthNumber(int m, int n, int k) { if (m > n) { int t = m; m = n; n = t; } int lo = 1, hi = m * n; while (lo < hi) { int mid = (lo + hi) >>> 1; int c = 0; for (int i = 1; i <= m; i++) { int q = mid / i; if (q == 0) break; c += q < n ? q : n; } if (c >= k) hi = mid; else lo = mid + 1; } return lo; } }
