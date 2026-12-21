package io.github.xplore.leetcode.p0044;

import java.util.*;
import java.math.*;

// Approach: greedy two pointers with backtracking to the last '*'.
// We remember where the last '*' was and how much text it has consumed; on a mismatch we let that '*' absorb one more character.
// Time: O(n*m) worst case (usually linear), Space: O(1).
public class Solution {
    public boolean isMatch(String text, String pattern) {
        // star = index of the last '*' in the pattern, retry = text position where that '*' started matching.
        int textIndex = 0, patternIndex = 0, star = -1, retry = 0;
        while (textIndex < text.length()) {
            // Characters match (or '?' matches any single character): advance both.
            if (patternIndex < pattern.length() && (pattern.charAt(patternIndex) == '?' || pattern.charAt(patternIndex) == text.charAt(textIndex))) {
                textIndex++;
                patternIndex++;
            // Found '*': remember it and first try matching zero characters.
            } else if (patternIndex < pattern.length() && pattern.charAt(patternIndex) == '*') {
                star = patternIndex++;
                retry = textIndex;
            // Mismatch but there was an earlier '*': let it absorb one more character and retry.
            } else if (star >= 0) {
                patternIndex = star + 1;
                textIndex = ++retry;
            } else {
                return false;
            }
        }
        // Remaining pattern characters must all be '*'.
        while (patternIndex < pattern.length() && pattern.charAt(patternIndex) == '*') patternIndex++;
        return patternIndex == pattern.length();
    }
}
