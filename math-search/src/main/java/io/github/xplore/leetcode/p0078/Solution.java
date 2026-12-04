package io.github.xplore.leetcode.p0078;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>(1 << nums.length);
        for (int mask = 0; mask < (1 << nums.length); mask++) {
            List<Integer> subset = new ArrayList<>(Integer.bitCount(mask));
            for (int bits = mask; bits != 0; bits &= bits - 1) {
                subset.add(nums[Integer.numberOfTrailingZeros(bits)]);
            }
            result.add(subset);
        }
        return result;
    }
}
