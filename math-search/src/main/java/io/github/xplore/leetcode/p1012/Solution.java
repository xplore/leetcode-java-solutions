package io.github.xplore.leetcode.p1012;

import java.util.*;
import java.math.*;

public class Solution {
    public int numDupDigitsAtMostN(int n) {
        char[] s = Integer.toString(n).toCharArray();
        int len = s.length;
        int unique = 0;
        for (int l = 1; l < len; l++) {
            unique += 9 * perm(9, l - 1);
        }
        boolean[] seen = new boolean[10];
        boolean full = true;
        for (int i = 0; i < len; i++) {
            int digit = s[i] - '0';
            for (int d = i == 0 ? 1 : 0; d < digit; d++) {
                if (!seen[d]) {
                    unique += perm(9 - i, len - i - 1);
                }
            }
            if (seen[digit]) {
                full = false;
                break;
            }
            seen[digit] = true;
        }
        if (full) {
            unique++;
        }
        return n - unique;
    }

    private int perm(int m, int r) {
        int res = 1;
        for (int i = 0; i < r; i++) {
            res *= m - i;
        }
        return res;
    }
}
