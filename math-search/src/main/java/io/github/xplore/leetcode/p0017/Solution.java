package io.github.xplore.leetcode.p0017;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    private static final String[] LETTERS = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits.isEmpty()) return result;
        build(digits, 0, new char[digits.length()], result);
        return result;
    }
    private void build(String digits, int position, char[] word, List<String> result) {
        if (position == digits.length()) {
            result.add(new String(word));
            return;
        }
        String letters = LETTERS[digits.charAt(position) - '0'];
        for (int i = 0; i < letters.length(); i++) {
            word[position] = letters.charAt(i);
            build(digits, position + 1, word, result);
        }
    }
}
