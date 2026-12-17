package io.github.xplore.leetcode.p1096;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    private String s;
    private int pos;

    public List<String> braceExpansionII(String expression) {
        s = expression;
        pos = 0;
        return new ArrayList<>(parseExpr());
    }

    private TreeSet<String> parseExpr() {
        TreeSet<String> res = new TreeSet<>(parseTerm());
        while (pos < s.length() && s.charAt(pos) == ',') {
            pos++;
            res.addAll(parseTerm());
        }
        return res;
    }

    private TreeSet<String> parseTerm() {
        TreeSet<String> cur = new TreeSet<>();
        cur.add("");
        while (pos < s.length()) {
            char ch = s.charAt(pos);
            TreeSet<String> f;
            if (ch == '{') {
                pos++;
                f = parseExpr();
                pos++;
            } else if (ch >= 'a' && ch <= 'z') {
                pos++;
                f = new TreeSet<>();
                f.add(String.valueOf(ch));
            } else {
                break;
            }
            TreeSet<String> next = new TreeSet<>();
            for (String a : cur) {
                for (String b : f) {
                    next.add(a + b);
                }
            }
            cur = next;
        }
        return cur;
    }
}
