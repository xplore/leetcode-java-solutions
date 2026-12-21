package io.github.xplore.leetcode.p0903;

import java.util.*;
import java.math.*;

// Approach: DP where memo[j] = number of permutations of the first i+1 numbers whose last element has rank j; prefix sums implement 'I' (increase) and 'D' (decrease).
// Note: written in a compact style on one line.
// Time: O(n^2), Space: O(n).
public class Solution { public int numPermsDISequence(String text) { final int modulus = 1000000007; int textLength = text.length(); int[] memo = new int[textLength + 2]; int[] nextMemo = new int[textLength + 2]; memo[0] = 1; for (int textIndex = 1; textIndex <= textLength; textIndex++) { if (text.charAt(textIndex - 1) == 'I') { int sum = 0; for (int innerIndex = 0; innerIndex <= textIndex; innerIndex++) { nextMemo[innerIndex] = sum; if (innerIndex < textIndex) { sum += memo[innerIndex]; if (sum >= modulus) sum -= modulus; } } } else { int sum = 0; for (int innerIndex = textIndex; innerIndex >= 0; innerIndex--) { nextMemo[innerIndex] = sum; if (innerIndex > 0) { sum += memo[innerIndex - 1]; if (sum >= modulus) sum -= modulus; } } } int[] values = memo; memo = nextMemo; nextMemo = values; } int right = 0; for (int textIndex = 0; textIndex <= textLength; textIndex++) { right += memo[textIndex]; if (right >= modulus) right -= modulus; } return right; } }
