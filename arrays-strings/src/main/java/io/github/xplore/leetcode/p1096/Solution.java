package io.github.xplore.leetcode.p1096;

import java.util.*;
import java.math.*;

// Approach: recursive descent parser. An expression is a comma-separated union of terms; a term is a concatenation of letters or braced sub-expressions (cartesian product). TreeSet keeps results unique and sorted.
// Time: output-size dependent, Space: output-size dependent.
import java.util.*;

public class Solution {
    private String s;
    private int pos;

    public List<String> braceExpansionII(String expression) {
        s = expression;
        pos = 0;
        return new ArrayList<>(parseExpr());
    }

    // expression := term (',' term)*  -> union of the sets.
    private TreeSet<String> parseExpr() {
        TreeSet<String> res = new TreeSet<>(parseTerm());
        while (pos < s.length() && s.charAt(pos) == ',') {
            pos++;
            res.addAll(parseTerm());
        }
        return res;
    }

    // term := (letter | '{' expression '}')+ -> product of the sets.
    private TreeSet<String> parseTerm() {
        TreeSet<String> cur = new TreeSet<>();
        cur.add("");
        while (pos < s.length()) {
            char character = s.charAt(pos);
            TreeSet<String> set;
            // Braced group: parse the inner expression recursively.
            if (character == '{') {
                pos++;
                set = parseExpr();
                pos++;
            } else if (character >= 'a' && character <= 'z') {
                pos++;
                set = new TreeSet<>();
                set.add(String.valueOf(character));
            } else {
                break;
            }
            // Cartesian product: every prefix joined with every suffix.
            TreeSet<String> next = new TreeSet<>();
            for (String text : cur) {
                for (String otherText : set) {
                    next.add(text + otherText);
                }
            }
            cur = next;
        }
        return cur;
    }
}
