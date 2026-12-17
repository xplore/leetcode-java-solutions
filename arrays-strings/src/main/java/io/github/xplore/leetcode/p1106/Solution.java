package io.github.xplore.leetcode.p1106;

import java.util.*;
import java.math.*;

public class Solution {
    private String s;
    private int i;

    public boolean parseBoolExpr(String expression) {
        s = expression;
        i = 0;
        return parse();
    }

    private boolean parse() {
        char c = s.charAt(i++);
        if (c == 't') {
            return true;
        }
        if (c == 'f') {
            return false;
        }
        i++;
        boolean res;
        if (c == '!') {
            res = !parse();
        } else {
            res = c == '&';
            while (s.charAt(i) != ')') {
                if (s.charAt(i) == ',') {
                    i++;
                    continue;
                }
                boolean v = parse();
                res = c == '&' ? (res && v) : (res || v);
            }
        }
        i++;
        return res;
    }
}
