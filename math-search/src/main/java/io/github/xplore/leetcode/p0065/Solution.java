package io.github.xplore.leetcode.p0065;

import java.util.*;
import java.math.*;

// Approach: single scan with flags for digit, dot and exponent.
// A sign is only legal at the start or right after 'e'/'E'; a dot cannot follow another dot or an exponent;
// an exponent needs digits before it and new digits after it.
// Time: O(n), Space: O(1).
public class Solution {
    public boolean isNumber(String text) {
        // Flags: have we seen a digit (in the current part), a dot, an exponent?
        boolean digit = false, dot = false, exponent = false;
        for (int charIndex = 0; charIndex < text.length(); charIndex++) {
            char character = text.charAt(charIndex);
            if (character >= '0' && character <= '9') {
                digit = true;
            // A sign must be first or directly after an exponent marker.
            } else if (character == '+' || character == '-') {
                if (charIndex > 0 && text.charAt(charIndex - 1) != 'e' && text.charAt(charIndex - 1) != 'E') return false;
            } else if (character == '.') {
                // Only one dot, and never inside the exponent.
                if (dot || exponent) return false;
                dot = true;
            } else if (character == 'e' || character == 'E') {
                // Only one exponent, and it needs digits before it; digits are required again after it.
                if (exponent || !digit) return false;
                exponent = true;
                digit = false;
            } else {
                return false;
            }
        }
        // Valid only if the last part ended with digits.
        return digit;
    }
}
