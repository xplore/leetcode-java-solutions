package io.github.xplore.leetcode.p0060;

import java.util.*;
import java.math.*;

// Approach: factorial number system.
// Each digit of the k-th permutation is found by dividing the (zero-based) index by the factorial of the remaining positions;
// a bitmask records which digits are already used.
// Time: O(n^2), Space: O(1) extra.
public class Solution {
    public String getPermutation(int digitCount, int sequenceIndex) {
        // factorial = n!
        int factorial = 1;
        for (int index = 2; index <= digitCount; index++) factorial *= index;
        int used = 0;
        StringBuilder result = new StringBuilder(digitCount);
        // Convert k to a zero-based index.
        sequenceIndex--;
        for (int remaining = digitCount; remaining > 0; remaining--) {
            // Number of permutations that start with each possible next digit.
            factorial /= remaining;
            // How many unused digits to skip.
            int rank = sequenceIndex / factorial;
            sequenceIndex %= factorial;
            // Pick the rank-th unused digit.
            for (int digit = 1; digit <= digitCount; digit++) {
                if ((used & (1 << digit)) != 0) continue;
                if (rank-- == 0) {
                    result.append(digit);
                    used |= 1 << digit;
                    break;
                }
            }
        }
        return result.toString();
    }
}
