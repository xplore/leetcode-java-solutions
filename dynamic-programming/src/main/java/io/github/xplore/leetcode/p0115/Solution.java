package io.github.xplore.leetcode.p0115;

import java.util.*;
import java.math.*;

// Approach: 1-D DP from the right. counts[j] = number of ways the suffix of the pattern starting at j
// appears as a subsequence of the processed suffix of the text.
// Counts are capped at Integer.MAX_VALUE to avoid overflow.
// Time: O(m*n), Space: O(n).
public class Solution {
    public int numDistinct(String text, String otherText) {
        if (otherText.length() > text.length()) return 0;
        int[] counts = new int[otherText.length() + 1];
        // An empty pattern suffix matches exactly one way.
        counts[otherText.length()] = 1;
        for (int index = text.length() - 1; index >= 0; index--) {
            for (int charIndex = 0; charIndex < otherText.length(); charIndex++) {
                // If characters match, add the ways that use this character to those that skip it.
                if (text.charAt(index) == otherText.charAt(charIndex)) {
                    counts[charIndex] = (int) Math.min(Integer.MAX_VALUE, (long) counts[charIndex] + counts[charIndex + 1]);
                }
            }
        }
        return counts[0];
    }
}
