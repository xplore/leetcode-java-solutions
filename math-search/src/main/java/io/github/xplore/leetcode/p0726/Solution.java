package io.github.xplore.leetcode.p0726;

import java.util.*;
import java.math.*;

public class Solution {
    public String countOfAtoms(String formula) {
        char[] s = formula.toCharArray();
        java.util.Map<String, Integer> counts = new java.util.HashMap<>();
        int[] multipliers = new int[s.length + 1];
        multipliers[0] = 1;
        int top = 0, number = 0, place = 1;
        for (int i = s.length - 1; i >= 0; i--) {
            char c = s[i];
            if (c >= '0' && c <= '9') {
                number += (c - '0') * place;
                place *= 10;
                continue;
            }
            int count = place == 1 ? 1 : number;
            number = 0;
            place = 1;
            if (c == ')') {
                multipliers[top + 1] = multipliers[top] * count;
                top++;
            } else if (c == '(') {
                top--;
            } else {
                int end = i + 1;
                while (s[i] >= 'a' && s[i] <= 'z') i--;
                counts.merge(new String(s, i, end - i), multipliers[top] * count, Integer::sum);
            }
        }
        String[] names = counts.keySet().toArray(new String[0]);
        java.util.Arrays.sort(names);
        StringBuilder result = new StringBuilder();
        for (String name : names) {
            result.append(name);
            int count = counts.get(name);
            if (count > 1) result.append(count);
        }
        return result.toString();
    }
}
