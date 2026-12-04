package io.github.xplore.leetcode.p0150;

import java.util.*;
import java.math.*;

public class Solution {
    public int evalRPN(String[] tokens) {
        int[] stack = new int[(tokens.length + 1) / 2];
        int size = 0;
        for (String token : tokens) {
            if (token.length() == 1 && "+-*/".indexOf(token.charAt(0)) >= 0) {
                int right = stack[--size];
                int left = stack[size - 1];
                stack[size - 1] = switch (token.charAt(0)) {
                    case '+' -> left + right;
                    case '-' -> left - right;
                    case '*' -> left * right;
                    default -> left / right;
                };
            } else stack[size++] = Integer.parseInt(token);
        }
        return stack[0];
    }
}
