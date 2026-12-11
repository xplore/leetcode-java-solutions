package io.github.xplore.leetcode.p0736;

import java.util.*;
import java.math.*;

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
        if (s[pos] != '(') return isNumberStart() ? number() : lookup(token());
        pos++;
        String op = token();
        pos++;
        int result;
        if (op.equals("add")) {
            int a = eval(); pos++;
            result = a + eval();
        } else if (op.equals("mult")) {
            int a = eval(); pos++;
            result = a * eval();
        } else {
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
        for (int i = scopes.size() - 1; i >= 0; i--) {
            Integer value = scopes.get(i).get(name);
            if (value != null) return value;
        }
        throw new IllegalStateException("Unbound variable " + name);
    }
}
