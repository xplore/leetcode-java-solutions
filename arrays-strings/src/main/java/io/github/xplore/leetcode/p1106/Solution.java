package io.github.xplore.leetcode.p1106;

import java.util.*;
import java.math.*;

// Approach: recursive descent. Read one character: 't'/'f' are leaves; otherwise it is an operator followed by '(' operands ')'.
// Time: O(n), Space: O(depth).
public class Solution {
    private String s;
    private int i;

    public boolean parseBoolExpr(String expression) {
        s = expression;
        i = 0;
        return parse();
    }

    private boolean parse() {
        char character = s.charAt(i++);
        // Leaf values.
        if (character == 't') {
            return true;
        }
        if (character == 'f') {
            return false;
        }
        // Skip the opening parenthesis.
        i++;
        boolean res;
        // NOT has exactly one operand.
        if (character == '!') {
            res = !parse();
        } else {
            // AND starts true, OR starts false (res = operator is '&').
            res = character == '&';
            while (s.charAt(i) != ')') {
                // Skip separators between operands.
                if (s.charAt(i) == ',') {
                    i++;
                    continue;
                }
                boolean flag = parse();
                res = character == '&' ? (res && flag) : (res || flag);
            }
        }
        // Skip the closing parenthesis.
        i++;
        return res;
    }
}
