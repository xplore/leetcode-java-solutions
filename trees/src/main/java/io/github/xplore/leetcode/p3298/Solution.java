package io.github.xplore.leetcode.p3298;

import java.util.*;
import java.math.*;

// Approach: Two pointers. For each left end, extend the right end until the window covers all
// letters of word2 with multiplicity; every longer substring from that left end is also valid.
// Time: O(n + m), Space: O(1)
public class Solution {
    public long validSubstringCount(String word1, String word2) {
        int textLength = word1.length();
        // Remaining need per letter (can go negative when window has surplus).
        int[] neededCount = new int[26];
        for (int position = 0; position < word2.length(); position++) {
            neededCount[word2.charAt(position) - 'a']++;
        }
        // Number of letters still missing from the window (with multiplicity).
        int missingTotal = word2.length();
        long validCount = 0;
        int rightEnd = 0;
        for (int leftStart = 0; leftStart < textLength; leftStart++) {
            // Extend the window until it contains every required letter.
            while (rightEnd < textLength && missingTotal > 0) {
                int letter = word1.charAt(rightEnd) - 'a';
                if (neededCount[letter] > 0) {
                    missingTotal--;
                }
                neededCount[letter]--;
                rightEnd++;
            }
            // Window is not valid and cannot grow: no further left ends work either.
            if (missingTotal > 0) {
                break;
            }
            // All substrings starting at leftStart and ending at or after rightEnd - 1 are valid.
            validCount += textLength - rightEnd + 1;
            // Remove the left character before moving the start forward.
            int removedLetter = word1.charAt(leftStart) - 'a';
            neededCount[removedLetter]++;
            if (neededCount[removedLetter] > 0) {
                missingTotal++;
            }
        }
        return validCount;
    }
}
