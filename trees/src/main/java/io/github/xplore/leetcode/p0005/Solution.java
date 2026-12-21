package io.github.xplore.leetcode.p0005;

import java.util.*;
import java.math.*;

// Approach: expand around every possible center.
// Each index is the middle of an odd palindrome and the gap after it is the middle of an even palindrome;
// we keep the longest one found.
// Time: O(n^2), Space: O(1).
public class Solution {
    public String longestPalindrome(String text) {
        int bestStart = 0;
        int bestLength = 1;
        // Try every character (and gap) as the center of a palindrome.
        for (int center = 0; center < text.length(); center++) {
            // Odd-length palindrome centered at 'center'.
            int odd = expand(text, center, center);
            // Even-length palindrome centered between 'center' and 'center + 1'.
            int even = expand(text, center, center + 1);
            int length = Math.max(odd, even);
            // Record the start and length of the best palindrome so far.
            if (length > bestLength) {
                bestStart = center - (length - 1) / 2;
                bestLength = length;
            }
        }
        return text.substring(bestStart, bestStart + bestLength);
    }

    private int expand(String text, int left, int right) {
        // Grow outwards while both ends match.
        while (left >= 0 && right < text.length() && text.charAt(left) == text.charAt(right)) {
            left--;
            right++;
        }
        // Length of the palindrome found (the loop overshoots by one on each side).
        return right - left - 1;
    }
}
