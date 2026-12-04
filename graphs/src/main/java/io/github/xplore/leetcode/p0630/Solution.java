package io.github.xplore.leetcode.p0630;

import java.util.*;
import java.math.*;

import java.util.*; class Solution { int[] h; int sz; public int scheduleCourse(int[][] courses) { Arrays.sort(courses, (a, b) -> a[1] - b[1]); h = new int[courses.length + 1]; sz = 0; int t = 0; for (int[] c : courses) { t += c[0]; int v = c[0]; int i = sz++; while (i > 0) { int p = (i - 1) >> 1; if (h[p] >= v) break; h[i] = h[p]; i = p; } h[i] = v; if (t > c[1]) { t -= h[0]; int x = h[--sz]; i = 0; while (true) { int l = 2 * i + 1; if (l >= sz) break; if (l + 1 < sz && h[l + 1] > h[l]) l++; if (h[l] <= x) break; h[i] = h[l]; i = l; } h[i] = x; } } return sz; } }
