package io.github.xplore.leetcode.p0306;

import java.util.*;
import java.math.*;

// Approach: choose the first two numbers (no leading zeros) and check whether the rest of the string follows the additive sequence.
// Strings are added digit by digit to avoid overflow.
// Time: O(n^3), Space: O(n).
public class Solution {
    public boolean isAdditiveNumber(String num) {
        int numLength = num.length();
        // Try every length for the first number, then for the second.
        for (int firstEnd = 1; firstEnd <= numLength / 2; firstEnd++) {
            if (firstEnd > 1 && num.charAt(0) == '0') break;
            for (int secondEnd = firstEnd + 1; numLength - secondEnd >= Math.max(firstEnd, secondEnd - firstEnd); secondEnd++) {
                if (secondEnd > firstEnd + 1 && num.charAt(firstEnd) == '0') break;
                String first = num.substring(0, firstEnd), second = num.substring(firstEnd, secondEnd);
                int position = secondEnd;
                // Keep generating the next sum and verify it matches the string.
                while (position < numLength) {
                    String sum = add(first, second);
                    if (!num.startsWith(sum, position)) break;
                    position += sum.length();
                    first = second;
                    second = sum;
                }
                if (position == numLength) return true;
            }
        }
        return false;
    }
    // Add two decimal strings.
    private String add(String text, String otherText) {
        StringBuilder result = new StringBuilder();
        int index = text.length() - 1, innerIndex = otherText.length() - 1, carry = 0;
        while (index >= 0 || innerIndex >= 0 || carry != 0) {
            if (index >= 0) carry += text.charAt(index--) - '0';
            if (innerIndex >= 0) carry += otherText.charAt(innerIndex--) - '0';
            result.append(carry % 10);
            carry /= 10;
        }
        return result.reverse().toString();
    }
}
