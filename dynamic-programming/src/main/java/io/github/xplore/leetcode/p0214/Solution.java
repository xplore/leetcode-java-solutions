package io.github.xplore.leetcode.p0214;

import java.util.*;
import java.math.*;

// Approach: KMP prefix function. Find the longest prefix of the text that is a palindrome (by matching text against its reverse),
// then prepend the reverse of the remaining suffix.
// Time: O(n), Space: O(n).
public class Solution {
    public String shortestPalindrome(String text) {
        int textLength = text.length();
        if (textLength < 2) return text;
        // prefix[i] = KMP failure function of the text.
        int[] prefix = new int[textLength];
        for (int textIndex = 1, matched = 0; textIndex < textLength; textIndex++) {
            while (matched > 0 && text.charAt(textIndex) != text.charAt(matched)) matched = prefix[matched - 1];
            if (text.charAt(textIndex) == text.charAt(matched)) matched++;
            prefix[textIndex] = matched;
        }
        // Match the reversed text against the text to find the longest palindromic prefix.
        int matched = 0;
        for (int index = textLength - 1; index >= 0; index--) {
            while (matched > 0 && text.charAt(index) != text.charAt(matched)) matched = prefix[matched - 1];
            if (text.charAt(index) == text.charAt(matched)) matched++;
        }
        // Reverse the non-palindromic tail and put it in front.
        StringBuilder result = new StringBuilder(2 * textLength - matched);
        for (int index = textLength - 1; index >= matched; index--) result.append(text.charAt(index));
        return result.append(text).toString();
    }
}
