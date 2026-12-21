package io.github.xplore.leetcode.p0010;

import java.util.*;
import java.math.*;

// Approach: dynamic programming over prefixes.
// match[i][j] is true if the first i characters of the text match the first j characters of the pattern.
// '*' either removes the previous token (zero uses) or consumes one more matching character.
// Time: O(n*m), Space: O(n*m).
public class Solution {
    public boolean isMatch(String text, String pattern) {
        boolean[][] match = new boolean[text.length() + 1][pattern.length() + 1];
        // Empty text matches empty pattern.
        match[0][0] = true;

        // Fill the table for every prefix of the text and pattern.
        for (int charIndex = 0; charIndex <= text.length(); charIndex++) {
            for (int innerIndex = 1; innerIndex <= pattern.length(); innerIndex++) {
                char token = pattern.charAt(innerIndex - 1);
                // '*' stands for zero or more of the previous token.
                if (token == '*') {
                    char repeated = pattern.charAt(innerIndex - 2);
                    // Zero occurrences: skip 'token*' entirely.
                    match[charIndex][innerIndex] = match[charIndex][innerIndex - 2]
                            // One more occurrence: current text character matches the token and the shorter text already matched.
                            || (charIndex > 0 && matches(text.charAt(charIndex - 1), repeated) && match[charIndex - 1][innerIndex]);
                } else {
                    // Ordinary character or '.': must match the current character and the previous prefixes must match.
                    match[charIndex][innerIndex] = charIndex > 0 && matches(text.charAt(charIndex - 1), token) && match[charIndex - 1][innerIndex - 1];
                }
            }
        }
        return match[text.length()][pattern.length()];
    }

    // '.' matches any character; otherwise the characters must be equal.
    private boolean matches(char character, char token) {
        return token == '.' || token == character;
    }
}
