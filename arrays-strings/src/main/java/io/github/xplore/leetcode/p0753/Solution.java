package io.github.xplore.leetcode.p0753;

import java.util.*;
import java.math.*;

// Approach: de Bruijn sequence by greedy 'prefer largest digit' walk over the graph of (n-1)-digit states, never reusing an edge.
// Time: O(k^n), Space: O(k^n).
public class Solution {
    public String crackSafe(int digits, int symbols) {
        int mod = 1;
        for (int index = 1; index < digits; index++) mod *= symbols;
        int total = mod * symbols;
        boolean[] visited = new boolean[total];
        StringBuilder answer = new StringBuilder(total + digits - 1);
        for (int index = 0; index < digits; index++) answer.append('0');
        visited[0] = true;
        for (int code = 0, step = 1; step < total; step++) {
            int base = (code % mod) * symbols;
            // Take the largest unused next digit from the current state.
            for (int digit = symbols - 1; digit >= 0; digit--) {
                if (!visited[base + digit]) {
                    code = base + digit;
                    visited[code] = true;
                    answer.append((char) ('0' + digit));
                    break;
                }
            }
        }
        return answer.toString();
    }
}
