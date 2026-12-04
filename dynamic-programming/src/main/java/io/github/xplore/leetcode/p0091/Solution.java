package io.github.xplore.leetcode.p0091;

import java.util.*;
import java.math.*;

public class Solution {
    public int numDecodings(String s) {
        int twoBack = 1, previous = s.charAt(0) == '0' ? 0 : 1;
        for (int i = 1; i < s.length(); i++) {
            int current = s.charAt(i) == '0' ? 0 : previous;
            int pair = (s.charAt(i - 1) - '0') * 10 + s.charAt(i) - '0';
            if (pair >= 10 && pair <= 26) current += twoBack;
            twoBack = previous;
            previous = current;
        }
        return previous;
    }
}
