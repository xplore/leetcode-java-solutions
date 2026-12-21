package io.github.xplore.leetcode.p0128;

import java.util.*;
import java.math.*;

// Approach: put all numbers in a hash set; only start counting from numbers that begin a run (value - 1 absent).
// Time: O(n), Space: O(n).
import java.util.*;
public class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> values = new HashSet<>();
        for (int value : nums) values.add(value);
        int best = 0;
        for (int value : values) {
            // Not the start of a run: skip.
            if (value != Integer.MIN_VALUE && values.contains(value - 1)) continue;
            int length = 1, current = value;
            // Extend the run while the next value exists.
            while (current != Integer.MAX_VALUE && values.contains(current + 1)) {
                current++;
                length++;
            }
            best = Math.max(best, length);
        }
        return best;
    }
}
