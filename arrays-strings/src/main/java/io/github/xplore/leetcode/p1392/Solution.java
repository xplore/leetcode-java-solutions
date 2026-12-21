package io.github.xplore.leetcode.p1392;

import java.util.*;
import java.math.*;

// Approach: KMP failure function: the last value is the length of the longest proper prefix that is also a suffix.
// Time: O(n), Space: O(n).
public class Solution {
    public String longestPrefix(String text) {
        int textLength = text.length();
        int[] borderLengths = new int[textLength];
        for (int textIndex = 1; textIndex < textLength; textIndex++) {
            // Start from the border length of the previous prefix.
            int innerIndex = borderLengths[textIndex - 1];
            // Fall back through shorter borders until the next character matches.
            while (innerIndex > 0 && text.charAt(textIndex) != text.charAt(innerIndex)) innerIndex = borderLengths[innerIndex - 1];
            // Extend the border if it matches.
            if (text.charAt(textIndex) == text.charAt(innerIndex)) innerIndex++;
            borderLengths[textIndex] = innerIndex;
        }
        // The longest happy prefix is the longest border of the whole string.
        return text.substring(0, borderLengths[textLength - 1]);
    }
}
