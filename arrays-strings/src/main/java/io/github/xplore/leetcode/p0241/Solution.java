package io.github.xplore.leetcode.p0241;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<Integer> diffWaysToCompute(String expression) {
        return compute(expression, 0, expression.length(), new HashMap<>());
    }
    private List<Integer> compute(String expression, int start, int end, Map<Integer, List<Integer>> memo) {
        int key = start * (expression.length() + 1) + end;
        if (memo.containsKey(key)) return memo.get(key);
        List<Integer> result = new ArrayList<>();
        for (int i = start; i < end; i++) {
            char operator = expression.charAt(i);
            if (operator >= '0' && operator <= '9') continue;
            List<Integer> left = compute(expression, start, i, memo);
            List<Integer> right = compute(expression, i + 1, end, memo);
            for (int a : left) {
                for (int b : right) {
                    result.add(switch (operator) {
                        case '+' -> a + b;
                        case '-' -> a - b;
                        default -> a * b;
                    });
                }
            }
        }
        if (result.isEmpty()) {
            int value = 0;
            for (int i = start; i < end; i++) value = value * 10 + expression.charAt(i) - '0';
            result.add(value);
        }
        memo.put(key, result);
        return result;
    }
}
