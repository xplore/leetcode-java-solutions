package io.github.xplore.leetcode.p0753;

import java.util.*;
import java.math.*;

public class Solution {
    public String crackSafe(int n, int k) {
        int mod = 1;
        for (int i = 1; i < n; i++) mod *= k;
        int total = mod * k;
        boolean[] visited = new boolean[total];
        StringBuilder answer = new StringBuilder(total + n - 1);
        for (int i = 0; i < n; i++) answer.append('0');
        visited[0] = true;
        for (int code = 0, step = 1; step < total; step++) {
            int base = (code % mod) * k;
            for (int digit = k - 1; digit >= 0; digit--) {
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
