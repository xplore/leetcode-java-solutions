package io.github.xplore.leetcode.p1092;

import java.util.*;
import java.math.*;

// Approach: DP over suffixes gives the length of the longest common subsequence; then walk both strings, emitting shared characters once and otherwise the character that keeps the LCS larger.
// Time: O(n*m), Space: O(n*m).
public class Solution {
    public String shortestCommonSupersequence(String str1, String str2) {
        int str1Length = str1.length(), str2Length = str2.length();
        // memo[i][j] = LCS length of str1[i..] and str2[j..].
        int[][] memo = new int[str1Length + 1][str2Length + 1];
        for (int index = str1Length - 1; index >= 0; index--) {
            for (int innerIndex = str2Length - 1; innerIndex >= 0; innerIndex--) {
                // Matching characters extend the common subsequence.
                if (str1.charAt(index) == str2.charAt(innerIndex)) {
                    memo[index][innerIndex] = memo[index + 1][innerIndex + 1] + 1;
                } else {
                    // Otherwise skip a character from one of the strings.
                    memo[index][innerIndex] = Math.max(memo[index + 1][innerIndex], memo[index][innerIndex + 1]);
                }
            }
        }
        // The supersequence length is n + m - LCS.
        StringBuilder builder = new StringBuilder(str1Length + str2Length - memo[0][0]);
        int index = 0, innerIndex = 0;
        while (index < str1Length && innerIndex < str2Length) {
            char character = str1.charAt(index), otherCharacter = str2.charAt(innerIndex);
            // Shared character: emit it once.
            if (character == otherCharacter) {
                builder.append(character);
                index++;
                innerIndex++;
            // Skip the character of str1 or str2 that loses less of the LCS.
            } else if (memo[index + 1][innerIndex] >= memo[index][innerIndex + 1]) {
                builder.append(character);
                index++;
            } else {
                builder.append(otherCharacter);
                innerIndex++;
            }
        }
        // Append whatever is left over.
        builder.append(str1, index, str1Length);
        builder.append(str2, innerIndex, str2Length);
        return builder.toString();
    }
}
