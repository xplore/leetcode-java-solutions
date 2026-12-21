package io.github.xplore.leetcode.p0067;

import java.util.*;
import java.math.*;

// Approach: add digit by digit from the right with a carry (schoolbook addition).
// Time: O(max(m, n)), Space: O(max(m, n)).
public class Solution {
    public String addBinary(String text, String otherText) {
        StringBuilder result = new StringBuilder(Math.max(text.length(), otherText.length()) + 1);
        int index = text.length() - 1, innerIndex = otherText.length() - 1, carry = 0;
        // Continue while either string has digits left or a carry remains.
        while (index >= 0 || innerIndex >= 0 || carry != 0) {
            if (index >= 0) carry += text.charAt(index--) - '0';
            if (innerIndex >= 0) carry += otherText.charAt(innerIndex--) - '0';
            // The low bit of the running sum is the output digit; the high bit is the new carry.
            result.append(carry & 1);
            carry >>= 1;
        }
        // Digits were produced least significant first, so reverse them.
        return result.reverse().toString();
    }
}
