package io.github.xplore.leetcode.p1250;

import java.util.*;
import java.math.*;

// Approach: by Bezout's identity, the array is good iff the gcd of all numbers is 1.
// Time: O(n log m), Space: O(1).
public class Solution {
    public boolean isGoodArray(int[] nums) {
        int group = 0;
        // Running gcd of the numbers seen so far.
        for (int num : nums) {
            int first = group;
            int second = num;
            // Euclid's algorithm.
            while (second != 0) {
                int target = first % second;
                first = second;
                second = target;
            }
            group = first;
            // gcd 1 can never grow again: done.
            if (group == 1) {
                return true;
            }
        }
        return group == 1;
    }
}
