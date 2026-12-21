package io.github.xplore.leetcode.p0775;

import java.util.*;
import java.math.*;

// Approach: every global inversion is local iff no element is more than one position away from its sorted place (nums[i] is within 1 of i).
// Time: O(n), Space: O(1).
public class Solution {
    public boolean isIdealPermutation(int[] nums) {
        for (int numIndex=0;numIndex<nums.length;numIndex++)
            if (Math.abs(nums[numIndex]-numIndex)>1) return false;
        return true;
    }
}
