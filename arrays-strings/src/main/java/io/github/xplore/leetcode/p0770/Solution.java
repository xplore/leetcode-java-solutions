package io.github.xplore.leetcode.p0770;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    private final Map<String, Integer> vals = new HashMap<>();
    private String s;
    private int pos;

    public List<String> basicCalculatorIV(String expression, String[] evalvars, int[] evalints) {
        for (int i = 0; i < evalvars.length; i++) {
            vals.put(evalvars[i], evalints[i]);
        }
        s = expression;
        pos = 0;
        Map<String, Integer> result = expr();
        List<String> keys = new ArrayList<>();
        for (Map.Entry<String, Integer> e : result.entrySet()) {
            if (e.getValue() != 0) {
                keys.add(e.getKey());
            }
        }
        keys.sort((a, b) -> {
            int da = degree(a);
            int db = degree(b);
            if (da != db) {
                return db - da;
            }
            return a.compareTo(b);
        });
        List<String> ans = new ArrayList<>(keys.size());
        for (String k : keys) {
            int c = result.get(k);
            ans.add(k.isEmpty() ? String.valueOf(c) : c + "*" + k);
        }
        return ans;
    }

    private int degree(String key) {
        if (key.isEmpty()) {
            return 0;
        }
        int d = 1;
        for (int i = 0; i < key.length(); i++) {
            if (key.charAt(i) == '*') {
                d++;
            }
        }
        return d;
    }

    private void skip() {
        while (pos < s.length() && s.charAt(pos) == ' ') {
            pos++;
        }
    }

    private Map<String, Integer> expr() {
        Map<String, Integer> res = term();
        while (true) {
            skip();
            if (pos >= s.length()) {
                break;
            }
            char c = s.charAt(pos);
            if (c != '+' && c != '-') {
                break;
            }
            pos++;
            Map<String, Integer> rhs = term();
            int sign = c == '+' ? 1 : -1;
            for (Map.Entry<String, Integer> e : rhs.entrySet()) {
                res.merge(e.getKey(), sign * e.getValue(), Integer::sum);
            }
        }
        return res;
    }

    private Map<String, Integer> term() {
        Map<String, Integer> res = factor();
        while (true) {
            skip();
            if (pos >= s.length() || s.charAt(pos) != '*') {
                break;
            }
            pos++;
            res = multiply(res, factor());
        }
        return res;
    }

    private Map<String, Integer> factor() {
        skip();
        Map<String, Integer> res = new HashMap<>();
        char c = s.charAt(pos);
        if (c == '(') {
            pos++;
            res = expr();
            skip();
            pos++;
            return res;
        }
        int start = pos;
        if (Character.isDigit(c)) {
            while (pos < s.length() && Character.isDigit(s.charAt(pos))) {
                pos++;
            }
            res.put("", Integer.parseInt(s.substring(start, pos)));
        } else {
            while (pos < s.length() && Character.isLetter(s.charAt(pos))) {
                pos++;
            }
            String name = s.substring(start, pos);
            Integer v = vals.get(name);
            if (v != null) {
                res.put("", v);
            } else {
                res.put(name, 1);
            }
        }
        return res;
    }

    private Map<String, Integer> multiply(Map<String, Integer> a, Map<String, Integer> b) {
        Map<String, Integer> res = new HashMap<>();
        for (Map.Entry<String, Integer> ea : a.entrySet()) {
            for (Map.Entry<String, Integer> eb : b.entrySet()) {
                res.merge(mergeKeys(ea.getKey(), eb.getKey()), ea.getValue() * eb.getValue(), Integer::sum);
            }
        }
        return res;
    }

    private String mergeKeys(String a, String b) {
        if (a.isEmpty()) {
            return b;
        }
        if (b.isEmpty()) {
            return a;
        }
        String[] x = a.split("\\*");
        String[] y = b.split("\\*");
        StringBuilder sb = new StringBuilder(a.length() + b.length() + 1);
        int i = 0, j = 0;
        while (i < x.length || j < y.length) {
            String t;
            if (j >= y.length || (i < x.length && x[i].compareTo(y[j]) <= 0)) {
                t = x[i++];
            } else {
                t = y[j++];
            }
            if (sb.length() > 0) {
                sb.append('*');
            }
            sb.append(t);
        }
        return sb.toString();
    }
}
