package io.github.xplore.leetcode.p0316;

import java.util.*;
import java.math.*;

// Approach: greedy monotonic stack.
// Keep letters in increasing order; pop a larger top letter if it appears again later.
// Time: O(n), Space: O(1).
public class Solution {
    public String removeDuplicateLetters(String text) {
        // remaining[c] = occurrences of c not yet processed.
        int[] remaining = new int[26];
        for (int charIndex = 0; charIndex < text.length(); charIndex++) remaining[text.charAt(charIndex) - 'a']++;
        boolean[] used = new boolean[26];
        char[] stack = new char[26];
        int size = 0;
        for (int charIndex = 0; charIndex < text.length(); charIndex++) {
            char character = text.charAt(charIndex);
            remaining[character - 'a']--;
            // Already in the answer.
            if (used[character - 'a']) continue;
            // Pop larger letters that can still be placed later.
            while (size > 0 && stack[size - 1] > character && remaining[stack[size - 1] - 'a'] > 0) {
                used[stack[--size] - 'a'] = false;
            }
            stack[size++] = character;
            used[character - 'a'] = true;
        }
        return new String(stack, 0, size);
    }
}
