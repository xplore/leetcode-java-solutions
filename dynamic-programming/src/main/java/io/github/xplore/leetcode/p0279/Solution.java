package io.github.xplore.leetcode.p0279;

import java.util.*;
import java.math.*;

// Approach: number theory (Lagrange's four-square theorem + Legendre's three-square theorem).
// Perfect square -> 1; of form 4^a(8b+7) -> 4; sum of two squares -> 2; otherwise 3.
// Time: O(sqrt n), Space: O(1).
public class Solution {
    public int numSquares(int number) {
        // A perfect square needs one term.
        if (square(number)) return 1;
        int reduced = number;
        // Remove factors of 4: the form 4^a(8b+7) needs exactly 4 squares.
        while (reduced % 4 == 0) reduced /= 4;
        if (reduced % 8 == 7) return 4;
        // Try to write the number as the sum of two squares.
        for (int first = 1; first * first <= number; first++) {
            if (square(number - first * first)) return 2;
        }
        return 3;
    }
    private boolean square(int value) {
        int root = (int) Math.sqrt(value);
        return root * root == value;
    }
}
