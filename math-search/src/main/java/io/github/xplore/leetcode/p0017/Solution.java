package io.github.xplore.leetcode.p0017;

import java.util.*;
import java.math.*;

// Approach: backtracking over the digits.
// For each digit we try each of its letters, writing the choice into a shared buffer; a full buffer is one combination.
// Time: O(4^n * n), Space: O(n) recursion.
import java.util.*;
public class Solution {
    // Letters for each digit 0-9 (0 and 1 have none).
    private static final String[] LETTERS = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        // No digits means no combinations.
        if (digits.isEmpty()) return result;
        build(digits, 0, new char[digits.length()], result);
        return result;
    }
    private void build(String digits, int position, char[] word, List<String> result) {
        // All digits chosen: emit the combination.
        if (position == digits.length()) {
            result.add(new String(word));
            return;
        }
        // Try every letter of the current digit and recurse to the next digit.
        String letters = LETTERS[digits.charAt(position) - '0'];
        for (int charIndex = 0; charIndex < letters.length(); charIndex++) {
            word[position] = letters.charAt(charIndex);
            build(digits, position + 1, word, result);
        }
    }
}
