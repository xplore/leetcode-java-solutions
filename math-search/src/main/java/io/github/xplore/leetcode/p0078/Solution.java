package io.github.xplore.leetcode.p0078;

import java.util.*;
import java.math.*;

// Approach: enumerate all 2^n bitmasks; bit i of the mask says whether nums[i] is in the subset.
// Time: O(n * 2^n), Space: O(n * 2^n) for the output.
import java.util.*;
public class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>(1 << nums.length);
        // Each mask represents one subset.
        for (int mask = 0; mask < (1 << nums.length); mask++) {
            List<Integer> subset = new ArrayList<>(Integer.bitCount(mask));
            // Visit the set bits of the mask (clearing the lowest set bit each time).
            for (int bits = mask; bits != 0; bits &= bits - 1) {
                subset.add(nums[Integer.numberOfTrailingZeros(bits)]);
            }
            result.add(subset);
        }
        return result;
    }
}
