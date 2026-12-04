package io.github.xplore.leetcode.p0639;

import java.util.*;
import java.math.*;

public class Solution { public int numDecodings(String s) { long M = 1000000007L; long e0 = 1, e1 = 0, e2 = 0; for (int i = 0; i < s.length(); i++) { char c = s.charAt(i); long f0, f1, f2; if (c == '*') { f0 = 9 * e0 + 9 * e1 + 6 * e2; f1 = e0; f2 = e0; } else { f0 = (c > '0' ? e0 : 0) + e1 + (c <= '6' ? e2 : 0); f1 = c == '1' ? e0 : 0; f2 = c == '2' ? e0 : 0; } e0 = f0 % M; e1 = f1; e2 = f2; } return (int) e0; } }
