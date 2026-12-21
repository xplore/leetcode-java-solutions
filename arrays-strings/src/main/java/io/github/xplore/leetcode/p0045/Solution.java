package io.github.xplore.leetcode.p0045;

import java.util.*;
import java.math.*;

// Approach: greedy BFS-by-levels.
// We track the farthest index reachable with the current number of jumps; when we reach the end of that range we must make another jump.
// Time: O(n), Space: O(1).
public class Solution {
    public int jump(int[] nums) {
        int jumps = 0, end = 0, farthest = 0;
        for (int index = 0; index < nums.length - 1; index++) {
            // Farthest position reachable from any index seen so far.
            farthest = Math.max(farthest, index + nums[index]);
            // Reached the end of the current jump's range: take another jump.
            if (index == end) {
                jumps++;
                end = farthest;
                // Already able to reach the last index.
                if (end >= nums.length - 1) break;
            }
        }
        return jumps;
    }
}
