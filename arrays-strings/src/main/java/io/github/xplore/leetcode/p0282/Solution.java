package io.github.xplore.leetcode.p0282;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<String> addOperators(String num, int target) {
        List<String> result = new ArrayList<>();
        search(num, target, 0, 0, 0, new StringBuilder(), result);
        return result;
    }
    private void search(String num, int target, int start, long value, long last,
                        StringBuilder expression, List<String> result) {
        if (start == num.length()) {
            if (value == target) result.add(expression.toString());
            return;
        }
        long operand = 0;
        int originalLength = expression.length();
        for (int end = start; end < num.length(); end++) {
            if (end > start && num.charAt(start) == '0') break;
            operand = operand * 10 + num.charAt(end) - '0';
            if (start == 0) {
                expression.append(num, start, end + 1);
                search(num, target, end + 1, operand, operand, expression, result);
                expression.setLength(originalLength);
                continue;
            }
            expression.append('+').append(num, start, end + 1);
            search(num, target, end + 1, value + operand, operand, expression, result);
            expression.setLength(originalLength);
            expression.append('-').append(num, start, end + 1);
            search(num, target, end + 1, value - operand, -operand, expression, result);
            expression.setLength(originalLength);
            expression.append('*').append(num, start, end + 1);
            search(num, target, end + 1, value - last + last * operand, last * operand, expression, result);
            expression.setLength(originalLength);
        }
    }
}
