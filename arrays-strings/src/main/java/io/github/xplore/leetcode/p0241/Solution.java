package io.github.xplore.leetcode.p0241;

import java.util.*;
import java.math.*;

// Approach: divide and conquer on every operator; memoised by the (start, end) substring.
// Combine every left result with every right result. A substring with no operator is just a number.
// Time: O(Catalan(n)), Space: O(Catalan(n)).
import java.util.*;
public class Solution {
    public List<Integer> diffWaysToCompute(String expression) {
        return compute(expression, 0, expression.length(), new HashMap<>());
    }
    private List<Integer> compute(String expression, int start, int end, Map<Integer, List<Integer>> memo) {
        int key = start * (expression.length() + 1) + end;
        if (memo.containsKey(key)) return memo.get(key);
        List<Integer> result = new ArrayList<>();
        for (int index = start; index < end; index++) {
            char operator = expression.charAt(index);
            // Skip digits; operators are the split points.
            if (operator >= '0' && operator <= '9') continue;
            List<Integer> left = compute(expression, start, index, memo);
            List<Integer> right = compute(expression, index + 1, end, memo);
            // Combine all left and right results with this operator.
            for (int first : left) {
                for (int second : right) {
                    result.add(switch (operator) {
                        case '+' -> first + second;
                        case '-' -> first - second;
                        default -> first * second;
                    });
                }
            }
        }
        // No operator found: the substring is a number.
        if (result.isEmpty()) {
            int value = 0;
            for (int index = start; index < end; index++) value = value * 10 + expression.charAt(index) - '0';
            result.add(value);
        }
        memo.put(key, result);
        return result;
    }
}
