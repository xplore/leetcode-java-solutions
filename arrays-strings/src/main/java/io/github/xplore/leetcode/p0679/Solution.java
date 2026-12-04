package io.github.xplore.leetcode.p0679;

import java.util.*;
import java.math.*;

public class Solution { public boolean judgePoint24(int[] cards) { double[] a = new double[4]; for (int i = 0; i < 4; i++) a[i] = cards[i]; return solve(a, 4); } private boolean solve(double[] a, int n) { if (n == 1) return Math.abs(a[0] - 24) < 1e-6; for (int i = 0; i < n; i++) { for (int j = i + 1; j < n; j++) { double x = a[i], y = a[j]; a[j] = a[n - 1]; for (int o = 0; o < 6; o++) { double r; if (o == 0) r = x + y; else if (o == 1) r = x - y; else if (o == 2) r = y - x; else if (o == 3) r = x * y; else if (o == 4) { if (Math.abs(y) < 1e-9) continue; r = x / y; } else { if (Math.abs(x) < 1e-9) continue; r = y / x; } a[i] = r; if (solve(a, n - 1)) return true; } a[i] = x; a[j] = y; } } return false; } }
