package io.github.xplore.leetcode.p0055;

import java.util.*;
import java.math.*;

// Approach: greedy - track the farthest index reachable so far.
// If we ever stand on an index beyond that reach we are stuck; reaching the last index means success.
// Time: O(n), Space: O(1).
public class Solution {
    public boolean canJump(int[] nums) {
        int farthest = 0;
        // Only indices within the current reach can be stood on.
        for (int index = 0; index <= farthest && index < nums.length; index++) {
            farthest = Math.max(farthest, index + nums[index]);
            // The end is reachable.
            if (farthest >= nums.length - 1) return true;
        }
        return false;
    }
}
