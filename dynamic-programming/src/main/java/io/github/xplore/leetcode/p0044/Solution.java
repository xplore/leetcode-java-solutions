package io.github.xplore.leetcode.p0044;

import java.util.*;
import java.math.*;

public class Solution {
    public boolean isMatch(String s, String p) {
        int text = 0, pattern = 0, star = -1, retry = 0;
        while (text < s.length()) {
            if (pattern < p.length() && (p.charAt(pattern) == '?' || p.charAt(pattern) == s.charAt(text))) {
                text++;
                pattern++;
            } else if (pattern < p.length() && p.charAt(pattern) == '*') {
                star = pattern++;
                retry = text;
            } else if (star >= 0) {
                pattern = star + 1;
                text = ++retry;
            } else {
                return false;
            }
        }
        while (pattern < p.length() && p.charAt(pattern) == '*') pattern++;
        return pattern == p.length();
    }
}
