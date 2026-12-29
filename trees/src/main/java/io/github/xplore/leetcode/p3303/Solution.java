package io.github.xplore.leetcode.p3303;

import java.util.*;
import java.math.*;

// Approach: For each start, compute longest matching prefix of pattern (Z-function on pattern + s)
// and longest matching suffix (Z-function on reversed strings); a start works if prefix + suffix >= length - 1.
// Time: O(textLength + patternLength), Space: O(textLength + patternLength)
public class Solution {
    public int minStartingIndex(String s, String pattern) {
        // Rename inputs to descriptive locals
        String text = s;
        int textLength = text.length();
        int patternLength = pattern.length();
        if (patternLength > textLength) {
            return -1;
        }

        // Prefix matches: commonPrefix[start] = lcp(text[start..], pattern)
        int[] commonPrefix = matchLengths(pattern, text);

        // Suffix matches on reversed strings
        String reversedPattern = new StringBuilder(pattern).reverse().toString();
        String reversedText = new StringBuilder(text).reverse().toString();
        int[] reversedCommon = matchLengths(reversedPattern, reversedText);

        // Try starts from the smallest index
        for (int start = 0; start + patternLength <= textLength; start++) {
            int prefixMatch = commonPrefix[start];
            // End position of the window maps to this index in the reversed text
            int reversedStart = textLength - (start + patternLength);
            int suffixMatch = reversedCommon[reversedStart];
            // At most one mismatch allowed: matched parts cover all but one character
            if (prefixMatch + suffixMatch >= patternLength - 1) {
                return start;
            }
        }
        return -1;
    }

    // Returns for each position of text the longest common prefix with pattern (capped at pattern length)
    private int[] matchLengths(String pattern, String text) {
        int patternLength = pattern.length();
        int textLength = text.length();
        int combinedLength = patternLength + 1 + textLength;
        char[] combined = new char[combinedLength];
        pattern.getChars(0, patternLength, combined, 0);
        combined[patternLength] = '#';
        text.getChars(0, textLength, combined, patternLength + 1);

        // Standard Z-function over the combined array
        int[] zValues = new int[combinedLength];
        int windowLeft = 0;
        int windowRight = 0;
        for (int position = 1; position < combinedLength; position++) {
            int length = 0;
            if (position < windowRight) {
                length = Math.min(windowRight - position, zValues[position - windowLeft]);
            }
            while (position + length < combinedLength && combined[length] == combined[position + length]) {
                length++;
            }
            zValues[position] = length;
            if (position + length > windowRight) {
                windowLeft = position;
                windowRight = position + length;
            }
        }

        // Extract the part that belongs to text
        int[] result = new int[textLength];
        for (int offset = 0; offset < textLength; offset++) {
            result[offset] = zValues[patternLength + 1 + offset];
        }
        return result;
    }
}
