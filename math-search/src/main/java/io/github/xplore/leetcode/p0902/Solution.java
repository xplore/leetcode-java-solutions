package io.github.xplore.leetcode.p0902;

import java.util.*;
import java.math.*;

// Approach: digit counting. Shorter lengths contribute digits^length each; for the same length compare digit by digit with the bound.
// Note: written in a compact style on one line.
// Time: O(log n * d), Space: O(log n).
public class Solution { public int atMostNGivenDigitSet(String[] digits, int bound) { String text = Integer.toString(bound); int textLength = text.length(), digitsLength = digits.length; int[] values = new int[digitsLength]; for (int digitsIndex = 0; digitsIndex < digitsLength; digitsIndex++) values[digitsIndex] = digits[digitsIndex].charAt(0) - '0'; int[] powers = new int[textLength]; powers[0] = 1; for (int textIndex = 1; textIndex < textLength; textIndex++) powers[textIndex] = powers[textIndex - 1] * digitsLength; int res = 0; for (int textIndex = 1; textIndex < textLength; textIndex++) res += powers[textIndex]; for (int textIndex = 0; textIndex < textLength; textIndex++) { int digit = text.charAt(textIndex) - '0'; int less = 0; boolean isEqualPrefix = false; for (int value : values) { if (value < digit) less++; else if (value == digit) isEqualPrefix = true; } res += less * powers[textLength - textIndex - 1]; if (!isEqualPrefix) return res; } return res + 1; } }
