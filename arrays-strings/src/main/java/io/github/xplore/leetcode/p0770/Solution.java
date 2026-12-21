package io.github.xplore.leetcode.p0770;

import java.util.*;
import java.math.*;

// Approach: recursive-descent parser building polynomials as maps from a term ('a*b' sorted variable names) to its coefficient.
// expr handles + and -, term handles *, factor handles numbers, variables and parentheses; known variables are replaced by their values.
// Time: depends on polynomial size, Space: O(terms).
import java.util.*;

public class Solution {
    private final Map<String, Integer> vals = new HashMap<>();
    private String s;
    private int pos;

    public List<String> basicCalculatorIV(String expression, String[] evalvars, int[] evalints) {
        for (int evalvarIndex = 0; evalvarIndex < evalvars.length; evalvarIndex++) {
            vals.put(evalvars[evalvarIndex], evalints[evalvarIndex]);
        }
        s = expression;
        pos = 0;
        Map<String, Integer> result = expr();
        List<String> keys = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : result.entrySet()) {
            if (entry.getValue() != 0) {
                keys.add(entry.getKey());
            }
        }
        // Order: higher degree first, then alphabetically.
        keys.sort((first, second) -> {
            int firstDegree = degree(first);
            int secondDegree = degree(second);
            if (firstDegree != secondDegree) {
                return secondDegree - firstDegree;
            }
            return first.compareTo(second);
        });
        List<String> ans = new ArrayList<>(keys.size());
        for (String key : keys) {
            int count = result.get(key);
            ans.add(key.isEmpty() ? String.valueOf(count) : count + "*" + key);
        }
        return ans;
    }

    private int degree(String key) {
        if (key.isEmpty()) {
            return 0;
        }
        int distance = 1;
        for (int charIndex = 0; charIndex < key.length(); charIndex++) {
            if (key.charAt(charIndex) == '*') {
                distance++;
            }
        }
        return distance;
    }

    private void skip() {
        while (pos < s.length() && s.charAt(pos) == ' ') {
            pos++;
        }
    }

    // expression := term (('+' | '-') term)*
    private Map<String, Integer> expr() {
        Map<String, Integer> res = term();
        while (true) {
            skip();
            if (pos >= s.length()) {
                break;
            }
            char character = s.charAt(pos);
            if (character != '+' && character != '-') {
                break;
            }
            pos++;
            Map<String, Integer> rhs = term();
            int sign = character == '+' ? 1 : -1;
            for (Map.Entry<String, Integer> entry : rhs.entrySet()) {
                res.merge(entry.getKey(), sign * entry.getValue(), Integer::sum);
            }
        }
        return res;
    }

    // term := factor ('*' factor)*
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

    // factor := '(' expression ')' | number | variable
    private Map<String, Integer> factor() {
        skip();
        Map<String, Integer> res = new HashMap<>();
        char character = s.charAt(pos);
        if (character == '(') {
            pos++;
            res = expr();
            skip();
            pos++;
            return res;
        }
        int start = pos;
        if (Character.isDigit(character)) {
            while (pos < s.length() && Character.isDigit(s.charAt(pos))) {
                pos++;
            }
            res.put("", Integer.parseInt(s.substring(start, pos)));
        } else {
            while (pos < s.length() && Character.isLetter(s.charAt(pos))) {
                pos++;
            }
            String name = s.substring(start, pos);
            Integer number = vals.get(name);
            if (number != null) {
                res.put("", number);
            } else {
                res.put(name, 1);
            }
        }
        return res;
    }

    // Multiply two polynomials term by term.
    private Map<String, Integer> multiply(Map<String, Integer> map, Map<String, Integer> otherMap) {
        Map<String, Integer> res = new HashMap<>();
        for (Map.Entry<String, Integer> firstEntry : map.entrySet()) {
            for (Map.Entry<String, Integer> secondEntry : otherMap.entrySet()) {
                res.merge(mergeKeys(firstEntry.getKey(), secondEntry.getKey()), firstEntry.getValue() * secondEntry.getValue(), Integer::sum);
            }
        }
        return res;
    }

    // Merge two sorted variable lists of a term.
    private String mergeKeys(String text, String otherText) {
        if (text.isEmpty()) {
            return otherText;
        }
        if (otherText.isEmpty()) {
            return text;
        }
        String[] strings = text.split("\\*");
        String[] otherStrings = otherText.split("\\*");
        StringBuilder builder = new StringBuilder(text.length() + otherText.length() + 1);
        int index = 0, innerIndex = 0;
        while (index < strings.length || innerIndex < otherStrings.length) {
            String otherOtherText;
            if (innerIndex >= otherStrings.length || (index < strings.length && strings[index].compareTo(otherStrings[innerIndex]) <= 0)) {
                otherOtherText = strings[index++];
            } else {
                otherOtherText = otherStrings[innerIndex++];
            }
            if (builder.length() > 0) {
                builder.append('*');
            }
            builder.append(otherOtherText);
        }
        return builder.toString();
    }
}
