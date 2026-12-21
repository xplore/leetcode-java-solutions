package io.github.xplore.leetcode.p0331;

import java.util.*;
import java.math.*;

// Approach: count open 'slots'. Start with one slot; each node uses one slot, and a non-null node adds two slots.
// The serialization is valid if we never run out of slots early and end with zero.
// Time: O(n), Space: O(1).
public class Solution {
    public boolean isValidSerialization(String preorder) {
        int slots = 1;
        for (int index = 0; index < preorder.length();) {
            // No free slot left but there are still nodes: invalid.
            if (slots == 0) return false;
            slots--;
            // A real node creates two child slots.
            if (preorder.charAt(index) != '#') slots += 2;
            while (index < preorder.length() && preorder.charAt(index) != ',') index++;
            index++;
        }
        return slots == 0;
    }
}
