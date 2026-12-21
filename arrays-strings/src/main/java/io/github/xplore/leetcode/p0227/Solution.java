package io.github.xplore.leetcode.p0227;

import java.util.*;
import java.math.*;

// Approach: single pass with the last term kept separately.
// '*' and '/' update the last term at once, '+' and '-' add it to the total and start a new term.
// Time: O(n), Space: O(1).
public class Solution {
    public int calculate(String text) {
        int total = 0, last = 0, number = 0;
        char operation = '+';
        for (int charIndex = 0; charIndex <= text.length(); charIndex++) {
            // An extra '+' at the end flushes the last number.
            char character = charIndex == text.length() ? '+' : text.charAt(charIndex);
            if (character >= '0' && character <= '9') {
                number = number * 10 + character - '0';
            } else if (character != ' ') {
                // Apply the previous operator to the number just read.
                switch (operation) {
                    case '+' -> { total += last; last = number; }
                    case '-' -> { total += last; last = -number; }
                    case '*' -> last *= number;
                    case '/' -> last /= number;
                }
                operation = character;
                number = 0;
            }
        }
        return total + last;
    }
}
