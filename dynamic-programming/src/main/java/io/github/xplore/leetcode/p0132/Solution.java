package io.github.xplore.leetcode.p0132;

import java.util.*;
import java.math.*;

// Approach: expand around every palindrome center (odd and even lengths).
// cuts[i] = minimum cuts for the first i characters (initially i - 1).
// Time: O(n^2), Space: O(n).
public class Solution {
    public int minCut(String text) {
        int textLength = text.length();
        int[] cuts = new int[textLength + 1];
        // Worst case: cut between every character (cuts[0] = -1 so the first piece costs 0).
        for (int textIndex = 0; textIndex <= textLength; textIndex++) cuts[textIndex] = textIndex - 1;
        for (int center = 0; center < textLength; center++) {
            // Odd-length palindromes around 'center'.
            for (int left = center, right = center; left >= 0 && right < textLength
                    && text.charAt(left) == text.charAt(right); left--, right++) {
                cuts[right + 1] = Math.min(cuts[right + 1], cuts[left] + 1);
            }
            // Even-length palindromes around 'center' and 'center + 1'.
            for (int left = center, right = center + 1; left >= 0 && right < textLength
                    && text.charAt(left) == text.charAt(right); left--, right++) {
                cuts[right + 1] = Math.min(cuts[right + 1], cuts[left] + 1);
            }
        }
        return cuts[textLength];
    }
}
