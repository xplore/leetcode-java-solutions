package io.github.xplore.leetcode.p0301;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<String> removeInvalidParentheses(String s) {
        List<String> result = new ArrayList<>();
        remove(s, 0, 0, '(', ')', result);
        return result;
    }
    private void remove(String s, int scanStart, int removalStart, char open, char close,
                        List<String> result) {
        int balance = 0;
        for (int i = scanStart; i < s.length(); i++) {
            if (s.charAt(i) == open) balance++;
            if (s.charAt(i) == close) balance--;
            if (balance >= 0) continue;
            for (int j = removalStart; j <= i; j++) {
                if (s.charAt(j) == close && (j == removalStart || s.charAt(j - 1) != close)) {
                    remove(s.substring(0, j) + s.substring(j + 1), i, j, open, close, result);
                }
            }
            return;
        }
        String reversed = new StringBuilder(s).reverse().toString();
        if (open == '(') remove(reversed, 0, 0, ')', '(', result);
        else result.add(reversed);
    }
}
