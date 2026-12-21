package io.github.xplore.leetcode.p0282;

import java.util.*;
import java.math.*;

// Approach: backtracking over where to cut the digit string and which operator ('+', '-', '*') to place.
// For '*' we undo the last term: value - last + last * operand. Operands with leading zeros are skipped.
// Time: O(4^n), Space: O(n).
import java.util.*;
public class Solution {
    public List<String> addOperators(String num, int target) {
        List<String> result = new ArrayList<>();
        search(num, target, 0, 0, 0, new StringBuilder(), result);
        return result;
    }
    private void search(String num, int target, int start, long value, long last,
                        StringBuilder expression, List<String> result) {
        // All digits used: keep the expression if it evaluates to the target.
        if (start == num.length()) {
            if (value == target) result.add(expression.toString());
            return;
        }
        long operand = 0;
        int originalLength = expression.length();
        for (int end = start; end < num.length(); end++) {
            // No leading zeros in multi-digit operands.
            if (end > start && num.charAt(start) == '0') break;
            operand = operand * 10 + num.charAt(end) - '0';
            // The first operand has no operator in front of it.
            if (start == 0) {
                expression.append(num, start, end + 1);
                search(num, target, end + 1, operand, operand, expression, result);
                expression.setLength(originalLength);
                continue;
            }
            // Try '+': add the operand.
            expression.append('+').append(num, start, end + 1);
            search(num, target, end + 1, value + operand, operand, expression, result);
            expression.setLength(originalLength);
            // Try '-': subtract the operand.
            expression.append('-').append(num, start, end + 1);
            search(num, target, end + 1, value - operand, -operand, expression, result);
            expression.setLength(originalLength);
            // Try '*': cancel the last term and multiply it by the operand.
            expression.append('*').append(num, start, end + 1);
            search(num, target, end + 1, value - last + last * operand, last * operand, expression, result);
            expression.setLength(originalLength);
        }
    }
}
