package io.github.xplore.leetcode.p1163;

import java.util.*;
import java.math.*;

// Approach: two-pointer comparison of candidate start positions (like finding the maximal suffix); the loser is discarded without rescanning.
// Time: O(n), Space: O(1).
public class Solution {
    public String lastSubstring(String text) {
        int textLength = text.length();
        // index = best start so far, innerIndex = challenger, count = matched length.
        int index = 0, innerIndex = 1, count = 0;
        while (innerIndex + count < textLength) {
            char character = text.charAt(index + count), otherCharacter = text.charAt(innerIndex + count);
            // Equal so far: extend the comparison.
            if (character == otherCharacter) {
                count++;
            // Challenger is bigger: it replaces the current best.
            } else if (character < otherCharacter) {
                index = Math.max(index + count + 1, innerIndex);
                innerIndex = index + 1;
                count = 0;
            // Current best wins: skip the challenger and its matched run.
            } else {
                innerIndex = innerIndex + count + 1;
                count = 0;
            }
        }
        return text.substring(index);
    }
}
