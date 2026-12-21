package io.github.xplore.leetcode.p0318;

import java.util.*;
import java.math.*;

// Approach: bitmask per word (bit i = letter i present); two words share no letters if their masks AND to zero.
// Time: O(n^2 + total length), Space: O(n).
public class Solution {
    public int maxProduct(String[] words) {
        int[] masks = new int[words.length];
        int best = 0;
        for (int wordIndex = 0; wordIndex < words.length; wordIndex++) {
            // Build this word's mask, then compare with every earlier word.
            for (int columnIndex = 0; columnIndex < words[wordIndex].length(); columnIndex++) masks[wordIndex] |= 1 << (words[wordIndex].charAt(columnIndex) - 'a');
            for (int innerIndex = 0; innerIndex < wordIndex; innerIndex++) {
                if ((masks[wordIndex] & masks[innerIndex]) == 0) best = Math.max(best, words[wordIndex].length() * words[innerIndex].length());
            }
        }
        return best;
    }
}
