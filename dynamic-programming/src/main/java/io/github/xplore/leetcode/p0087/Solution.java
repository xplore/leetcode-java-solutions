package io.github.xplore.leetcode.p0087;

import java.util.*;
import java.math.*;

public class Solution {
    public boolean isScramble(String s1, String s2) {
        int n = s1.length();
        return check(s1, s2, 0, 0, n, new byte[n * n * (n + 1)]);
    }
    private boolean check(String a, String b, int i, int j, int length, byte[] memo) {
        int n = a.length();
        int key = (i * n + j) * (n + 1) + length;
        if (memo[key] != 0) return memo[key] == 1;
        boolean equal = true;
        int[] counts = new int[26];
        for (int offset = 0; offset < length; offset++) {
            char first = a.charAt(i + offset), second = b.charAt(j + offset);
            equal &= first == second;
            counts[first - 'a']++;
            counts[second - 'a']--;
        }
        if (equal) {
            memo[key] = 1;
            return true;
        }
        for (int count : counts) {
            if (count != 0) {
                memo[key] = -1;
                return false;
            }
        }
        for (int split = 1; split < length; split++) {
            if ((check(a, b, i, j, split, memo)
                    && check(a, b, i + split, j + split, length - split, memo))
                    || (check(a, b, i, j + length - split, split, memo)
                    && check(a, b, i + split, j, length - split, memo))) {
                memo[key] = 1;
                return true;
            }
        }
        memo[key] = -1;
        return false;
    }
}
