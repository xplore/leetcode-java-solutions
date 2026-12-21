package io.github.xplore.leetcode.p0151;

import java.util.*;
import java.math.*;

// Approach: scan the string from the end, copying each word to the result with single spaces.
// Time: O(n), Space: O(n).
public class Solution {
    public String reverseWords(String text) {
        StringBuilder result = new StringBuilder(text.length());
        int end = text.length() - 1;
        while (end >= 0) {
            // Skip spaces, then find the start of the word.
            while (end >= 0 && text.charAt(end) == ' ') end--;
            if (end < 0) break;
            int start = end;
            while (start >= 0 && text.charAt(start) != ' ') start--;
            // Add a single space between words.
            if (result.length() > 0) result.append(' ');
            result.append(text, start + 1, end + 1);
            end = start - 1;
        }
        return result.toString();
    }
}
