package io.github.xplore.leetcode.p0001;

import java.util.*;
import java.math.*;

// Approach: one pass with a hash map from value to index.
// For each number we look up its complement (target - number); if it was seen earlier we are done.
// Time: O(n), Space: O(n).
import java.util.HashMap;
import java.util.Map;

public class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> indexByValue = new HashMap<>();
        // Check each number against the values seen so far.
        for (int numIndex = 0; numIndex < nums.length; numIndex++) {
            // The complement we need to reach the target; null means it has not been seen yet.
            Integer previous = indexByValue.get(target - nums[numIndex]);
            if (previous != null) {
                return new int[]{previous, numIndex};
            }
            // Remember this value's index for later numbers.
            indexByValue.put(nums[numIndex], numIndex);
        }
        return new int[0];
    }
}
