package io.github.xplore.leetcode.p0726;

import java.util.*;
import java.math.*;

// Approach: parse the formula from right to left, keeping a stack of multipliers for nested parentheses; each atom's count is multiplied by the current multiplier.
// Atom names are sorted for the output.
// Time: O(n log n), Space: O(n).
public class Solution {
    public String countOfAtoms(String formula) {
        char[] chars = formula.toCharArray();
        java.util.Map<String, Integer> counts = new java.util.HashMap<>();
        // multipliers[top] = product of all enclosing group multiples.
        int[] multipliers = new int[chars.length + 1];
        multipliers[0] = 1;
        int top = 0, number = 0, place = 1;
        for (int index = chars.length - 1; index >= 0; index--) {
            char character = chars[index];
            // Accumulate the number that follows an atom or ')' (digits are read right to left).
            if (character >= '0' && character <= '9') {
                number += (character - '0') * place;
                place *= 10;
                continue;
            }
            int count = place == 1 ? 1 : number;
            number = 0;
            place = 1;
            // ')' opens a group (when reading backwards): push a new multiplier.
            if (character == ')') {
                multipliers[top + 1] = multipliers[top] * count;
                top++;
            // '(' closes the group.
            } else if (character == '(') {
                top--;
            } else {
                // Atom name: uppercase letter followed by lowercase letters.
                int end = index + 1;
                while (chars[index] >= 'a' && chars[index] <= 'z') index--;
                counts.merge(new String(chars, index, end - index), multipliers[top] * count, Integer::sum);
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
