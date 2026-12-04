package io.github.xplore.leetcode.p0014;

import java.util.*;
import java.math.*;

public class Solution {
    public String longestCommonPrefix(String[] strs) {
        String first = strs[0];
        int length = first.length();
        for (int i = 1; i < strs.length && length > 0; i++) {
            String current = strs[i];
            int limit = Math.min(length, current.length());
            int common = 0;
            while (common < limit && first.charAt(common) == current.charAt(common)) {
                common++;
            }
            length = common;
        }
        return first.substring(0, length);
    }
}
