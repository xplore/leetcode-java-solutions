package io.github.xplore.leetcode.p0224;

import java.util.*;
import java.math.*;

// Approach: single pass keeping the sign that applies at each parenthesis depth.
// A '-' before '(' flips the sign for everything inside it; numbers are added with the current sign.
// Time: O(n), Space: O(n).
public class Solution {
    public int calculate(String text) {
        // signs[depth] = sign in effect for the contents of the current bracket level.
        int[] signs = new int[text.length() + 1];
        signs[0] = 1;
        int depth = 0, sign = 1, result = 0;
        for (int charIndex = 0; charIndex < text.length(); charIndex++) {
            char character = text.charAt(charIndex);
            // Parse a multi-digit number and add it with the current sign.
            if (character >= '0' && character <= '9') {
                int number = 0;
                while (charIndex < text.length() && text.charAt(charIndex) >= '0' && text.charAt(charIndex) <= '9') {
                    number = number * 10 + text.charAt(charIndex++) - '0';
                }
                charIndex--;
                result += sign * number;
            // '+' keeps the enclosing sign, '-' flips it.
            } else if (character == '+') {
                sign = signs[depth];
            } else if (character == '-') {
                sign = -signs[depth];
            // Entering brackets: remember the sign in front of them.
            } else if (character == '(') {
                signs[++depth] = sign;
            } else if (character == ')') {
                depth--;
            }
        }
        return result;
    }
}
