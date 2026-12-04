package io.github.xplore.leetcode.p0224;

import java.util.*;
import java.math.*;

public class Solution {
    public int calculate(String s) {
        int[] signs = new int[s.length() + 1];
        signs[0] = 1;
        int depth = 0, sign = 1, result = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                int number = 0;
                while (i < s.length() && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                    number = number * 10 + s.charAt(i++) - '0';
                }
                i--;
                result += sign * number;
            } else if (c == '+') {
                sign = signs[depth];
            } else if (c == '-') {
                sign = -signs[depth];
            } else if (c == '(') {
                signs[++depth] = sign;
            } else if (c == ')') {
                depth--;
            }
        }
        return result;
    }
}
