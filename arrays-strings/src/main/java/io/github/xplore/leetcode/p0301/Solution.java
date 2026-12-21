package io.github.xplore.leetcode.p0301;

import java.util.*;
import java.math.*;

// Approach: scan for the first prefix where closing brackets exceed opening ones, then try removing one closing bracket
// (skipping consecutive duplicates) and recurse. After a left-to-right pass, reverse the string and repeat for opening brackets.
// Time: O(2^n) worst case, Space: O(n).
import java.util.*;
public class Solution {
    public List<String> removeInvalidParentheses(String text) {
        List<String> result = new ArrayList<>();
        remove(text, 0, 0, '(', ')', result);
        return result;
    }
    private void remove(String text, int scanStart, int removalStart, char open, char close,
                        List<String> result) {
        int balance = 0;
        for (int charIndex = scanStart; charIndex < text.length(); charIndex++) {
            if (text.charAt(charIndex) == open) balance++;
            if (text.charAt(charIndex) == close) balance--;
            // Balanced so far: keep scanning.
            if (balance >= 0) continue;
            // Too many closing brackets: remove one of them from the prefix (skip equal neighbours to avoid duplicates).
            for (int innerIndex = removalStart; innerIndex <= charIndex; innerIndex++) {
                if (text.charAt(innerIndex) == close && (innerIndex == removalStart || text.charAt(innerIndex - 1) != close)) {
                    remove(text.substring(0, innerIndex) + text.substring(innerIndex + 1), charIndex, innerIndex, open, close, result);
                }
            }
            return;
        }
        // First pass done; now check the reversed string for extra '(' (roles of the brackets swap).
        String reversed = new StringBuilder(text).reverse().toString();
        if (open == '(') remove(reversed, 0, 0, ')', '(', result);
        else result.add(reversed);
    }
}
