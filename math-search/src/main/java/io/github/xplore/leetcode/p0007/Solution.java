package io.github.xplore.leetcode.p0007;

import java.util.*;
import java.math.*;

// Approach: pop digits from the end and push them onto the result, checking for 32-bit overflow before each push.
// Time: O(log10 |x|), Space: O(1).
public class Solution {
    public int reverse(int number) {
        int reversed = 0;
        // Peel off the last digit each iteration.
        while (number != 0) {
            int digit = number % 10;
            number /= 10;
            // If appending the digit would overflow an int, return 0 as the problem requires.
            if (reversed > Integer.MAX_VALUE / 10
                    || (reversed == Integer.MAX_VALUE / 10 && digit > Integer.MAX_VALUE % 10)
                    || reversed < Integer.MIN_VALUE / 10
                    || (reversed == Integer.MIN_VALUE / 10 && digit < Integer.MIN_VALUE % 10)) {
                return 0;
            }
            reversed = reversed * 10 + digit;
        }
        return reversed;
    }
}
