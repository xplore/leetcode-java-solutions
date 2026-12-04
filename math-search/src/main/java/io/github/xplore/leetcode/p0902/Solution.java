package io.github.xplore.leetcode.p0902;

import java.util.*;
import java.math.*;

public class Solution { public int atMostNGivenDigitSet(String[] digits, int n) { String s = Integer.toString(n); int L = s.length(), k = digits.length; int[] d = new int[k]; for (int i = 0; i < k; i++) d[i] = digits[i].charAt(0) - '0'; int[] pw = new int[L]; pw[0] = 1; for (int i = 1; i < L; i++) pw[i] = pw[i - 1] * k; int res = 0; for (int i = 1; i < L; i++) res += pw[i]; for (int i = 0; i < L; i++) { int c = s.charAt(i) - '0'; int less = 0; boolean eq = false; for (int x : d) { if (x < c) less++; else if (x == c) eq = true; } res += less * pw[L - i - 1]; if (!eq) return res; } return res + 1; } }
