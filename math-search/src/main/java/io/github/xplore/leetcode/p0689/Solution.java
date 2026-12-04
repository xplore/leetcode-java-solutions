package io.github.xplore.leetcode.p0689;

import java.util.*;
import java.math.*;

public class Solution { public int[] maxSumOfThreeSubarrays(int[] nums, int k) { int n = nums.length; int m = n - k + 1; int[] w = new int[m]; int s = 0; for (int i = 0; i < n; i++) { s += nums[i]; if (i >= k) s -= nums[i - k]; if (i >= k - 1) w[i - k + 1] = s; } int[] left = new int[m]; int[] right = new int[m]; int b = 0; for (int i = 0; i < m; i++) { if (w[i] > w[b]) b = i; left[i] = b; } b = m - 1; for (int i = m - 1; i >= 0; i--) { if (w[i] >= w[b]) b = i; right[i] = b; } int best = -1; int[] res = new int[3]; for (int j = k; j + k < m; j++) { int l = left[j - k], r = right[j + k]; int t = w[l] + w[j] + w[r]; if (t > best) { best = t; res[0] = l; res[1] = j; res[2] = r; } } return res; } }
