package io.github.xplore.leetcode.p0899;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public String orderlyQueue(String s, int k) {
        if (k > 1) {
            char[] c = s.toCharArray();
            Arrays.sort(c);
            return new String(c);
        }
        int n = s.length();
        int i = 0, j = 1, l = 0;
        while (i < n && j < n && l < n) {
            char a = s.charAt((i + l) % n), b = s.charAt((j + l) % n);
            if (a == b) { l++; continue; }
            if (a > b) i += l + 1; else j += l + 1;
            if (i == j) j++;
            l = 0;
        }
        int st = Math.min(i, j);
        return s.substring(st) + s.substring(0, st);
    }
}
