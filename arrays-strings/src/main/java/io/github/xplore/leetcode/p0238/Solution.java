package io.github.xplore.leetcode.p0238;

import java.util.*;
import java.math.*;

// Approach: two passes - prefix products going right, then multiply in suffix products going left.
// Time: O(n), Space: O(1) extra.
public class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];
        // result[i] = product of everything before i.
        int prefix = 1;
        for (int numIndex = 0; numIndex < nums.length; numIndex++) {
            result[numIndex] = prefix;
            prefix *= nums[numIndex];
        }
        // Multiply by the product of everything after i.
        int suffix = 1;
        for (int index = nums.length - 1; index >= 0; index--) {
            result[index] *= suffix;
            suffix *= nums[index];
        }
        return result;
    }
}
