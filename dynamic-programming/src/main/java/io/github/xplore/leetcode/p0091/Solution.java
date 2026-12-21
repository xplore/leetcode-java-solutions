package io.github.xplore.leetcode.p0091;

import java.util.*;
import java.math.*;

// Approach: DP with two rolling values (ways ending one and two characters back).
// A single digit adds ways if it is not '0'; a pair 10..26 adds the ways from two back.
// Time: O(n), Space: O(1).
public class Solution {
    public int numDecodings(String text) {
        // twoBack = ways for the prefix two characters back; previous = ways for the prefix one back.
        int twoBack = 1, previous = text.charAt(0) == '0' ? 0 : 1;
        for (int charIndex = 1; charIndex < text.length(); charIndex++) {
            // A non-zero digit can stand alone.
            int current = text.charAt(charIndex) == '0' ? 0 : previous;
            int pair = (text.charAt(charIndex - 1) - '0') * 10 + text.charAt(charIndex) - '0';
            // A valid two-digit code (10-26) extends the prefix two back.
            if (pair >= 10 && pair <= 26) current += twoBack;
            twoBack = previous;
            previous = current;
        }
        return previous;
    }
}
