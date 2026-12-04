package io.github.xplore.leetcode.p0214;

import java.util.*;
import java.math.*;

public class Solution {
    public String shortestPalindrome(String s) {
        int n = s.length();
        if (n < 2) return s;
        int[] prefix = new int[n];
        for (int i = 1, matched = 0; i < n; i++) {
            while (matched > 0 && s.charAt(i) != s.charAt(matched)) matched = prefix[matched - 1];
            if (s.charAt(i) == s.charAt(matched)) matched++;
            prefix[i] = matched;
        }
        int matched = 0;
        for (int i = n - 1; i >= 0; i--) {
            while (matched > 0 && s.charAt(i) != s.charAt(matched)) matched = prefix[matched - 1];
            if (s.charAt(i) == s.charAt(matched)) matched++;
        }
        StringBuilder result = new StringBuilder(2 * n - matched);
        for (int i = n - 1; i >= matched; i--) result.append(s.charAt(i));
        return result.append(s).toString();
    }
}
