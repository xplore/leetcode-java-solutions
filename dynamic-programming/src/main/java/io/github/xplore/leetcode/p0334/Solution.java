package io.github.xplore.leetcode.p0334;

import java.util.*;
import java.math.*;

// Approach: keep the smallest value seen and the smallest second value of an increasing pair.
// Any number bigger than both completes a triplet.
// Time: O(n), Space: O(1).
public class Solution {
    public boolean increasingTriplet(int[] nums) {
        int first = Integer.MAX_VALUE, second = Integer.MAX_VALUE;
        for (int value : nums) {
            // New smallest candidate for the first element.
            if (value <= first) first = value;
            // New smallest candidate for the second element of an increasing pair.
            else if (value <= second) second = value;
            // Bigger than the second: a triplet exists.
            else return true;
        }
        return false;
    }
}
