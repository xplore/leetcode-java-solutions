package io.github.xplore.leetcode.p0032;

import java.util.*;
import java.math.*;

// Approach: two passes counting parentheses (no stack).
// Left-to-right catches substrings where '(' are never outnumbered by ')'; right-to-left handles the opposite case.
// Whenever the counts are equal we have a valid substring of length 2*count.
// Time: O(n), Space: O(1).
public class Solution {
    public int longestValidParentheses(String text) {
        int best = 0, open = 0, close = 0;
        // Left to right: reset when ')' outnumber '('.
        for (int charIndex = 0; charIndex < text.length(); charIndex++) {
            if (text.charAt(charIndex) == '(') open++;
            else close++;
            if (open == close) best = Math.max(best, 2 * close);
            else if (close > open) { open = 0; close = 0; }
        }
        open = 0;
        close = 0;
        // Right to left: reset when '(' outnumber ')'.
        for (int index = text.length() - 1; index >= 0; index--) {
            if (text.charAt(index) == '(') open++;
            else close++;
            if (open == close) best = Math.max(best, 2 * open);
            else if (open > close) { open = 0; close = 0; }
        }
        return best;
    }
}
