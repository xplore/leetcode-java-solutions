package io.github.xplore.leetcode.p0014;

import java.util.*;
import java.math.*;

// Approach: compare every string with the first one and shrink the common prefix length.
// Time: O(total characters), Space: O(1).
public class Solution {
    public String longestCommonPrefix(String[] strs) {
        String first = strs[0];
        int length = first.length();
        // Stop early once the common prefix is empty.
        for (int index = 1; index < strs.length && length > 0; index++) {
            String current = strs[index];
            int limit = Math.min(length, current.length());
            int common = 0;
            // Count how many leading characters are shared with the current string.
            while (common < limit && first.charAt(common) == current.charAt(common)) {
                common++;
            }
            // The shared prefix can only get shorter.
            length = common;
        }
        return first.substring(0, length);
    }
}
