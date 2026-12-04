package io.github.xplore.leetcode.p0940;

import java.util.*;
import java.math.*;

public class Solution { public int distinctSubseqII(String s) { final int M = 1000000007; int[] end = new int[26]; int total = 0; for (int i = 0; i < s.length(); i++) { int c = s.charAt(i) - 'a'; int nw = (total + 1) % M; total = ((total + nw - end[c]) % M + M) % M; end[c] = nw; } return total; } }
