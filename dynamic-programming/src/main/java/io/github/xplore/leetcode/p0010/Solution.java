package io.github.xplore.leetcode.p0010;

import java.util.*;
import java.math.*;

public class Solution {
    public boolean isMatch(String s, String p) {
        boolean[][] match = new boolean[s.length() + 1][p.length() + 1];
        match[0][0] = true;

        for (int i = 0; i <= s.length(); i++) {
            for (int j = 1; j <= p.length(); j++) {
                char token = p.charAt(j - 1);
                if (token == '*') {
                    char repeated = p.charAt(j - 2);
                    match[i][j] = match[i][j - 2]
                            || (i > 0 && matches(s.charAt(i - 1), repeated) && match[i - 1][j]);
                } else {
                    match[i][j] = i > 0 && matches(s.charAt(i - 1), token) && match[i - 1][j - 1];
                }
            }
        }
        return match[s.length()][p.length()];
    }

    private boolean matches(char character, char token) {
        return token == '.' || token == character;
    }
}
