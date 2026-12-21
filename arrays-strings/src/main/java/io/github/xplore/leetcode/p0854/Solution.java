package io.github.xplore.leetcode.p0854;

import java.util.*;
import java.math.*;

// Approach: BFS over strings, each step fixing the first mismatching position by swapping in a character that matches the target.
// Only swaps that also improve the swapped position are tried.
// Time: exponential but small, Space: O(states).
import java.util.*;

public class Solution {
    public int kSimilarity(String firstText, String secondText) {
        if (firstText.equals(secondText)) return 0;
        int s1Length = firstText.length();
        ArrayDeque<String> queue = new ArrayDeque<>();
        HashSet<String> seen = new HashSet<>();
        queue.add(firstText);
        seen.add(firstText);
        int steps = 0;
        while (!queue.isEmpty()) {
            steps++;
            for (int size = queue.size(); size > 0; size--) {
                char[] chars = queue.poll().toCharArray();
                int index = 0;
                // First position where the strings differ.
                while (chars[index] == secondText.charAt(index)) index++;
                for (int s1Index = index + 1; s1Index < s1Length; s1Index++) {
                    // Swap a later matching character into this position (and not one already correct).
                    if (chars[s1Index] == secondText.charAt(index) && chars[s1Index] != secondText.charAt(s1Index)) {
                        char character = chars[index]; chars[index] = chars[s1Index]; chars[s1Index] = character;
                        String nextText = new String(chars);
                        if (nextText.equals(secondText)) return steps;
                        if (seen.add(nextText)) queue.add(nextText);
                        character = chars[index]; chars[index] = chars[s1Index]; chars[s1Index] = character;
                    }
                }
            }
        }
        return -1;
    }
}
