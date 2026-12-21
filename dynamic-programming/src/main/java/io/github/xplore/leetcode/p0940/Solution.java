package io.github.xplore.leetcode.p0940;

import java.util.*;
import java.math.*;

// Approach: DP on distinct subsequences ending with each letter: total = total + (total + 1) - end[letter].
// Note: written in a compact style on one line.
// Time: O(n), Space: O(1).
public class Solution { public int distinctSubseqII(String text) { final int modulus = 1000000007; int[] end = new int[26]; int total = 0; for (int charIndex = 0; charIndex < text.length(); charIndex++) { int count = text.charAt(charIndex) - 'a'; int newTotal = (total + 1) % modulus; total = ((total + newTotal - end[count]) % modulus + modulus) % modulus; end[count] = newTotal; } return total; } }
