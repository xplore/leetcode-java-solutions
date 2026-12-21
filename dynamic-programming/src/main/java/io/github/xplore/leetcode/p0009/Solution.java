package io.github.xplore.leetcode.p0009;

import java.util.*;
import java.math.*;

// Approach: reverse only the second half of the number and compare it with the first half (no string conversion).
// Time: O(log10 n), Space: O(1).
public class Solution {
    public boolean isPalindrome(int number) {
        // Negative numbers and non-zero numbers ending in 0 can never be palindromes.
        if (number < 0 || (number != 0 && number % 10 == 0)) {
            return false;
        }
        int reversedHalf = 0;
        // Move digits from the number to reversedHalf until we have processed half of the digits.
        while (number > reversedHalf) {
            reversedHalf = reversedHalf * 10 + number % 10;
            number /= 10;
        }
        // Even digit count: halves are equal; odd digit count: drop the middle digit of reversedHalf.
        return number == reversedHalf || number == reversedHalf / 10;
    }
}
