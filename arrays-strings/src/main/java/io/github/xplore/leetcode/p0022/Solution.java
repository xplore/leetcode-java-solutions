package io.github.xplore.leetcode.p0022;

import java.util.*;
import java.math.*;

// Approach: backtracking that builds the string character by character.
// We may add '(' while fewer than n are open, and ')' only while it would not exceed the number of '('.
// Time: O(4^n / sqrt(n)) (Catalan number of results), Space: O(n) recursion.
import java.util.*;
public class Solution {
    public List<String> generateParenthesis(int pairCount) {
        List<String> result = new ArrayList<>();
        generate(new char[2 * pairCount], 0, 0, 0, pairCount, result);
        return result;
    }
    private void generate(char[] text, int position, int open, int close, int pairCount, List<String> result) {
        // String is complete: store it.
        if (position == text.length) {
            result.add(new String(text));
            return;
        }
        // Can still open a parenthesis.
        if (open < pairCount) {
            text[position] = '(';
            generate(text, position + 1, open + 1, close, pairCount, result);
        }
        // Can close one only if there is an unmatched '('.
        if (close < open) {
            text[position] = ')';
            generate(text, position + 1, open, close + 1, pairCount, result);
        }
    }
}
