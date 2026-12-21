package io.github.xplore.leetcode.p0043;

import java.util.*;
import java.math.*;

// Approach: grade-school multiplication into a digit array.
// Digit i of num1 times digit j of num2 contributes to positions i+j and i+j+1 of the product.
// Time: O(m*n), Space: O(m+n).
public class Solution {
    public String multiply(String num1, String num2) {
        // Anything times zero is zero (also avoids leading-zero handling).
        if (num1.equals("0") || num2.equals("0")) return "0";
        // The product has at most len1 + len2 digits.
        int[] digits = new int[num1.length() + num2.length()];
        for (int index = num1.length() - 1; index >= 0; index--) {
            for (int innerIndex = num2.length() - 1; innerIndex >= 0; innerIndex--) {
                // Multiply the two digits and add what is already stored at the low position.
                int sum = digits[index + innerIndex + 1] + (num1.charAt(index) - '0') * (num2.charAt(innerIndex) - '0');
                // Keep one digit in the low position...
                digits[index + innerIndex + 1] = sum % 10;
                // ...and carry the rest into the next higher position.
                digits[index + innerIndex] += sum / 10;
            }
        }
        StringBuilder result = new StringBuilder(digits.length);
        // Skip a possible leading zero.
        int start = digits[0] == 0 ? 1 : 0;
        for (int digitIndex = start; digitIndex < digits.length; digitIndex++) result.append(digits[digitIndex]);
        return result.toString();
    }
}
