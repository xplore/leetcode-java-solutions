package io.github.xplore.leetcode.p0810;

import java.util.*;
import java.math.*;

// Approach: with an even number of numbers Alice always wins; with an odd count she wins only if the XOR is already 0.
// Time: O(n), Space: O(1).
public class Solution {
    public boolean xorGame(int[] nums) {
        if (nums.length % 2 == 0) return true;
        int xorSum = 0;
        for (int num : nums) xorSum ^= num;
        return xorSum == 0;
    }
}
