package io.github.xplore.leetcode.p0080;

import java.util.*;
import java.math.*;

// Approach: two-pointer overwrite.
// Keep a value if fewer than two values are kept, or it differs from the kept value two places back.
// Time: O(n), Space: O(1).
public class Solution {
    public int removeDuplicates(int[] nums) {
        int size = 0;
        for (int value : nums) {
            // nums[size - 2] is the second-to-last kept value: a third equal value is skipped.
            if (size < 2 || value != nums[size - 2]) nums[size++] = value;
        }
        return size;
    }
}
