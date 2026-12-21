package io.github.xplore.leetcode.p0828;

import java.util.*;
import java.math.*;

// Approach: for each letter, track the last two occurrences; a position contributes (distance to the previous occurrence) * (distance to the next occurrence) substrings where it is unique.
// Time: O(n), Space: O(1).
public class Solution {
    public int uniqueLetterString(String text) {
        int textLength = text.length();
        int[] last = new int[26];
        int[] prev = new int[26];
        java.util.Arrays.fill(last, -1);
        java.util.Arrays.fill(prev, -1);
        long res = 0;
        for (int textIndex = 0; textIndex < textLength; textIndex++) {
            int count = text.charAt(textIndex) - 'A';
            // Contribution of the previous occurrence, now that its next occurrence is known.
            if (last[count] >= 0) {
                res += (long) (last[count] - prev[count]) * (textIndex - last[count]);
            }
            prev[count] = last[count];
            last[count] = textIndex;
        }
        // Final contribution of each letter's last occurrence to the end of the string.
        for (int columnIndex = 0; columnIndex < 26; columnIndex++) {
            if (last[columnIndex] >= 0) {
                res += (long) (last[columnIndex] - prev[columnIndex]) * (textLength - last[columnIndex]);
            }
        }
        return (int) res;
    }
}
