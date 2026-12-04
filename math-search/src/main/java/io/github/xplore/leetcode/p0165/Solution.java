package io.github.xplore.leetcode.p0165;

import java.util.*;
import java.math.*;

public class Solution {
    public int compareVersion(String version1, String version2) {
        int i = 0, j = 0;
        while (i < version1.length() || j < version2.length()) {
            int first = 0, second = 0;
            while (i < version1.length() && version1.charAt(i) != '.') first = first * 10 + version1.charAt(i++) - '0';
            while (j < version2.length() && version2.charAt(j) != '.') second = second * 10 + version2.charAt(j++) - '0';
            if (first != second) return Integer.compare(first, second);
            i++;
            j++;
        }
        return 0;
    }
}
