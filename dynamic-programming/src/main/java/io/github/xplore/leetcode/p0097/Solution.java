package io.github.xplore.leetcode.p0097;

import java.util.*;
import java.math.*;

// Approach: 1-D DP; possible[j] = first i chars of text1 and first j chars of text2 can interleave to the first i+j chars of text3.
// The shorter string is used for the DP row.
// Time: O(m*n), Space: O(min(m, n)).
public class Solution {
    public boolean isInterleave(String firstText, String secondText, String thirdText) {
        // Lengths must add up.
        if (firstText.length() + secondText.length() != thirdText.length()) return false;
        // Keep the shorter string as the DP dimension.
        if (firstText.length() < secondText.length()) return isInterleave(secondText, firstText, thirdText);
        boolean[] possible = new boolean[secondText.length() + 1];
        // Using only the second string so far.
        possible[0] = true;
        for (int charIndex = 1; charIndex <= secondText.length(); charIndex++) {
            possible[charIndex] = possible[charIndex - 1] && secondText.charAt(charIndex - 1) == thirdText.charAt(charIndex - 1);
        }
        // Using i chars of the first string and 0 of the second.
        for (int charIndex = 1; charIndex <= firstText.length(); charIndex++) {
            possible[0] &= firstText.charAt(charIndex - 1) == thirdText.charAt(charIndex - 1);
            for (int innerIndex = 1; innerIndex <= secondText.length(); innerIndex++) {
                // The next char of the target must come from the first or the second string.
                char target = thirdText.charAt(charIndex + innerIndex - 1);
                possible[innerIndex] = (possible[innerIndex] && firstText.charAt(charIndex - 1) == target)
                        || (possible[innerIndex - 1] && secondText.charAt(innerIndex - 1) == target);
            }
        }
        return possible[secondText.length()];
    }
}
