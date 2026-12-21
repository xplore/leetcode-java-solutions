package io.github.xplore.leetcode.p0087;

import java.util.*;
import java.math.*;

// Approach: memoised recursion over (start in first, start in second, length).
// Substrings are scrambles if they are equal, or can be split so that parts match straight or swapped.
// Letter counts prune impossible cases quickly.
// Time: O(n^4), Space: O(n^3).
public class Solution {
    public boolean isScramble(String firstText, String secondText) {
        int firstLength = firstText.length();
        // memo[(i, j, length)]: 0 = unknown, 1 = scramble, -1 = not.
        return check(firstText, secondText, 0, 0, firstLength, new byte[firstLength * firstLength * (firstLength + 1)]);
    }
    private boolean check(String text, String otherText, int index, int innerIndex, int length, byte[] memo) {
        int textLength = text.length();
        int key = (index * textLength + innerIndex) * (textLength + 1) + length;
        if (memo[key] != 0) return memo[key] == 1;
        // Compare the two substrings and count letters at the same time.
        boolean equal = true;
        int[] counts = new int[26];
        for (int offset = 0; offset < length; offset++) {
            char first = text.charAt(index + offset), second = otherText.charAt(innerIndex + offset);
            equal &= first == second;
            counts[first - 'a']++;
            counts[second - 'a']--;
        }
        // Identical substrings are trivially scrambles.
        if (equal) {
            memo[key] = 1;
            return true;
        }
        // Different letter multisets can never be scrambles.
        for (int count : counts) {
            if (count != 0) {
                memo[key] = -1;
                return false;
            }
        }
        // Try every split point, both unswapped and swapped.
        for (int split = 1; split < length; split++) {
            if ((check(text, otherText, index, innerIndex, split, memo)
                    && check(text, otherText, index + split, innerIndex + split, length - split, memo))
                    || (check(text, otherText, index, innerIndex + length - split, split, memo)
                    && check(text, otherText, index + split, innerIndex, length - split, memo))) {
                memo[key] = 1;
                return true;
            }
        }
        memo[key] = -1;
        return false;
    }
}
