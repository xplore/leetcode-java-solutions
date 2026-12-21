package io.github.xplore.leetcode.p0330;

import java.util.*;
import java.math.*;

// Approach: greedy. 'missing' is the smallest sum that cannot yet be formed.
// If the next number covers it, extend the range; otherwise patch with 'missing' itself (doubling the range).
// Time: O(m + log n), Space: O(1).
public class Solution {
    public int minPatches(int[] nums, int limit) {
        long missing = 1;
        int index = 0, patches = 0;
        while (missing <= limit) {
            // Next number is usable: the reachable range grows to missing + nums[index].
            if (index < nums.length && nums[index] <= missing) missing += nums[index++];
            // Otherwise add a patch equal to 'missing', which doubles the reachable range.
            else {
                missing *= 2;
                patches++;
            }
        }
        return patches;
    }
}
