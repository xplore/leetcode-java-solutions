package io.github.xplore.leetcode.p0906;

import java.util.*;
import java.math.*;

public class Solution { private static boolean isPal(long x) { long rev = 0, t = x; while (t > 0) { rev = rev * 10 + t % 10; t /= 10; } return rev == x; } public int superpalindromesInRange(String left, String right) { long L = Long.parseLong(left), R = Long.parseLong(right); int count = 0; for (int h = 1; h < 100000; h++) { for (int t = 0; t < 2; t++) { long root = h; int x = t == 0 ? h : h / 10; while (x > 0) { root = root * 10 + x % 10; x /= 10; } if (root > 1000000000L) continue; long sq = root * root; if (sq > R) continue; if (sq >= L && isPal(sq)) count++; } } return count; } }
