package io.github.xplore.leetcode.p0198;

import java.util.*;
import java.math.*;

// Approach: DP with two rolling values: best loot up to the previous house and the one before.
// Time: O(n), Space: O(1).
public class Solution {
    public int rob(int[] nums) {
        int twoBack = 0, previous = 0;
        for (int value : nums) {
            // Either skip this house, or rob it and add to the best two houses back.
            int current = Math.max(previous, twoBack + value);
            twoBack = previous;
            previous = current;
        }
        return previous;
    }
}
