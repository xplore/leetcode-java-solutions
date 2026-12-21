package io.github.xplore.leetcode.p0076;

import java.util.*;
import java.math.*;

// Approach: sliding window with character counts.
// Expand the right edge until the window covers all required characters, then shrink from the left while it stays valid,
// recording the smallest window.
// Time: O(n + m), Space: O(1) (fixed 128-size array).
public class Solution {
    public String minWindow(String text, String otherText) {
        // needed[c] = how many of character c are still required (negative = surplus).
        int[] needed = new int[128];
        for (int charIndex = 0; charIndex < otherText.length(); charIndex++) needed[otherText.charAt(charIndex)]++;
        // 'missing' = number of required characters not yet covered.
        int missing = otherText.length(), left = 0, bestStart = 0, bestLength = Integer.MAX_VALUE;
        for (int right = 0; right < text.length(); right++) {
            // Add the right character; if it was still required, one fewer is missing.
            if (needed[text.charAt(right)]-- > 0) missing--;
            // Window is valid: record it and try to shrink from the left.
            while (missing == 0) {
                if (right - left + 1 < bestLength) {
                    bestStart = left;
                    bestLength = right - left + 1;
                }
                // Removing the left character may make the window invalid again.
                if (++needed[text.charAt(left++)] > 0) missing++;
            }
        }
        return bestLength == Integer.MAX_VALUE ? "" : text.substring(bestStart, bestStart + bestLength);
    }
}
