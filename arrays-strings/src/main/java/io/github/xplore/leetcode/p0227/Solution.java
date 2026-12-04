package io.github.xplore.leetcode.p0227;

import java.util.*;
import java.math.*;

public class Solution {
    public int calculate(String s) {
        int total = 0, last = 0, number = 0;
        char operation = '+';
        for (int i = 0; i <= s.length(); i++) {
            char c = i == s.length() ? '+' : s.charAt(i);
            if (c >= '0' && c <= '9') {
                number = number * 10 + c - '0';
            } else if (c != ' ') {
                switch (operation) {
                    case '+' -> { total += last; last = number; }
                    case '-' -> { total += last; last = -number; }
                    case '*' -> last *= number;
                    case '/' -> last /= number;
                }
                operation = c;
                number = 0;
            }
        }
        return total + last;
    }
}
