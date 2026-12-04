package io.github.xplore.leetcode.p0279;

import java.util.*;
import java.math.*;

public class Solution {
    public int numSquares(int n) {
        if (square(n)) return 1;
        int reduced = n;
        while (reduced % 4 == 0) reduced /= 4;
        if (reduced % 8 == 7) return 4;
        for (int first = 1; first * first <= n; first++) {
            if (square(n - first * first)) return 2;
        }
        return 3;
    }
    private boolean square(int value) {
        int root = (int) Math.sqrt(value);
        return root * root == value;
    }
}
