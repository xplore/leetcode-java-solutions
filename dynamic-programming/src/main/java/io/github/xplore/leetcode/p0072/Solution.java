package io.github.xplore.leetcode.p0072;

import java.util.*;
import java.math.*;

// Approach: Levenshtein distance with a rolling 1-D DP row.
// distance[j] = edits to turn the first i characters of word1 into the first j of word2.
// Time: O(m*n), Space: O(min(m, n)).
public class Solution {
    public int minDistance(String word1, String word2) {
        // Make word2 the shorter word so the DP row is small.
        if (word1.length() < word2.length()) return minDistance(word2, word1);
        int[] distance = new int[word2.length() + 1];
        // Row 0: turning an empty prefix into j characters costs j insertions.
        for (int distanceIndex = 0; distanceIndex < distance.length; distanceIndex++) distance[distanceIndex] = distanceIndex;
        for (int charIndex = 1; charIndex <= word1.length(); charIndex++) {
            // 'diagonal' holds the old value of distance[i-1][j-1].
            int diagonal = distance[0];
            distance[0] = charIndex;
            for (int innerIndex = 1; innerIndex <= word2.length(); innerIndex++) {
                int above = distance[innerIndex];
                // Equal characters cost nothing; otherwise 1 + min(replace, delete, insert).
                distance[innerIndex] = word1.charAt(charIndex - 1) == word2.charAt(innerIndex - 1)
                        ? diagonal : 1 + Math.min(diagonal, Math.min(above, distance[innerIndex - 1]));
                diagonal = above;
            }
        }
        return distance[word2.length()];
    }
}
