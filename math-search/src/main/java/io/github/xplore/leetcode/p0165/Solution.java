package io.github.xplore.leetcode.p0165;

import java.util.*;
import java.math.*;

// Approach: two pointers parse one revision number at a time from each version string; missing parts count as 0.
// Time: O(n + m), Space: O(1).
public class Solution {
    public int compareVersion(String version1, String version2) {
        int index = 0, innerIndex = 0;
        while (index < version1.length() || innerIndex < version2.length()) {
            // Parse the next number of each version (0 when exhausted).
            int first = 0, second = 0;
            while (index < version1.length() && version1.charAt(index) != '.') first = first * 10 + version1.charAt(index++) - '0';
            while (innerIndex < version2.length() && version2.charAt(innerIndex) != '.') second = second * 10 + version2.charAt(innerIndex++) - '0';
            if (first != second) return Integer.compare(first, second);
            // Skip the '.' separators.
            index++;
            innerIndex++;
        }
        return 0;
    }
}
