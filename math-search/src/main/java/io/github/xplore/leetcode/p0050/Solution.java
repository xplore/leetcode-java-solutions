package io.github.xplore.leetcode.p0050;

import java.util.*;
import java.math.*;

// Approach: fast exponentiation (exponentiation by squaring).
// Square the base each step and multiply it into the result whenever the matching bit of the exponent is 1;
// a negative exponent returns the reciprocal.
// Time: O(log |n|), Space: O(1).
public class Solution {
    public double myPow(double base, int power) {
        // Use long so -2^31 does not overflow when negated.
        long exponent = Math.abs((long) power);
        double result = 1.0;
        while (exponent > 0) {
            // This bit of the exponent is set: include the current power.
            if ((exponent & 1) != 0) result *= base;
            // Square the base for the next bit.
            base *= base;
            exponent >>= 1;
        }
        return power < 0 ? 1.0 / result : result;
    }
}
