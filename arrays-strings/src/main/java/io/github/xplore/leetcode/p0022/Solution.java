package io.github.xplore.leetcode.p0022;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        generate(new char[2 * n], 0, 0, 0, n, result);
        return result;
    }
    private void generate(char[] text, int position, int open, int close, int n, List<String> result) {
        if (position == text.length) {
            result.add(new String(text));
            return;
        }
        if (open < n) {
            text[position] = '(';
            generate(text, position + 1, open + 1, close, n, result);
        }
        if (close < open) {
            text[position] = ')';
            generate(text, position + 1, open, close + 1, n, result);
        }
    }
}
