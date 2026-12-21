package io.github.xplore.leetcode.p0287;

import java.util.*;
import java.math.*;

// Approach: Floyd's cycle detection. The duplicate value is the entry point of the cycle formed by i -> nums[i].
// Time: O(n), Space: O(1).
public class Solution {
    public int findDuplicate(int[] nums) {
        int slow = nums[0], fast = nums[0];
        // Phase 1: find a meeting point inside the cycle.
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);
        // Phase 2: the cycle entrance is the duplicate.
        int entry = nums[0];
        while (entry != slow) {
            entry = nums[entry];
            slow = nums[slow];
        }
        return entry;
    }
}
