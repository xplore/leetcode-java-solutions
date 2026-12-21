package io.github.xplore.leetcode.p0736;

import java.util.*;
import java.math.*;

// Approach: recursive-descent parser. let pushes a new scope of variables; add and mult evaluate two sub-expressions; variables are looked up from the innermost scope outward.
// Time: O(n), Space: O(n).
public class Solution {
    private char[] s;
    private int pos;
    private final java.util.ArrayList<java.util.HashMap<String, Integer>> scopes = new java.util.ArrayList<>();

    public int evaluate(String expression) {
        s = expression.toCharArray();
        pos = 0;
        return eval();
    }

    private int eval() {
        // A number or a variable.
        if (s[pos] != '(') return isNumberStart() ? number() : lookup(token());
        pos++;
        String operator = token();
        pos++;
        int result;
        // add and mult take two sub-expressions.
        if (operator.equals("add")) {
            int first = eval(); pos++;
            result = first + eval();
        } else if (operator.equals("mult")) {
            int first = eval(); pos++;
            result = first * eval();
        } else {
            // let: assignments in a new scope, then the final expression.
            java.util.HashMap<String, Integer> scope = new java.util.HashMap<>();
            scopes.add(scope);
            while (true) {
                if (s[pos] == '(' || isNumberStart()) { result = eval(); break; }
                String name = token();
                if (s[pos] == ')') { result = lookup(name); break; }
                pos++;
                scope.put(name, eval());
                pos++;
            }
            scopes.remove(scopes.size() - 1);
        }
        pos++;
        return result;
    }

    private boolean isNumberStart() {
        return s[pos] == '-' || (s[pos] >= '0' && s[pos] <= '9');
    }

    private int number() {
        boolean negative = s[pos] == '-';
        if (negative) pos++;
        int value = 0;
        while (pos < s.length && s[pos] >= '0' && s[pos] <= '9') value = value * 10 + (s[pos++] - '0');
        return negative ? -value : value;
    }

    private String token() {
        int start = pos;
        while (s[pos] != ' ' && s[pos] != ')') pos++;
        return new String(s, start, pos - start);
    }

    private int lookup(String name) {
        for (int index = scopes.size() - 1; index >= 0; index--) {
            Integer value = scopes.get(index).get(name);
            if (value != null) return value;
        }
        throw new IllegalStateException("Unbound variable " + name);
    }
}
