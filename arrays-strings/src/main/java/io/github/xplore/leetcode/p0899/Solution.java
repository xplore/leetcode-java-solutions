package io.github.xplore.leetcode.p0899;

import java.util.*;
import java.math.*;

// Approach: if k > 1 any permutation is reachable, so return the sorted string; if k = 1 only rotations are allowed, so find the lexicographically smallest rotation with a two-candidate scan.
// Time: O(n log n) or O(n), Space: O(n).
import java.util.*;

public class Solution {
    public String orderlyQueue(String text, int rotation) {
        // k >= 2: any order is possible.
        if (rotation > 1) {
            char[] chars = text.toCharArray();
            Arrays.sort(chars);
            return new String(chars);
        }
        int textLength = text.length();
        int index = 0, innerIndex = 1, left = 0;
        // k = 1: find the minimal rotation by comparing two candidate starts.
        while (index < textLength && innerIndex < textLength && left < textLength) {
            char character = text.charAt((index + left) % textLength), otherCharacter = text.charAt((innerIndex + left) % textLength);
            if (character == otherCharacter) { left++; continue; }
            if (character > otherCharacter) index += left + 1; else innerIndex += left + 1;
            if (index == innerIndex) innerIndex++;
            left = 0;
        }
        int start = Math.min(index, innerIndex);
        return text.substring(start) + text.substring(0, start);
    }
}
