package io.github.xplore.leetcode.p0050;

import java.util.*;
import java.math.*;

public class Solution {
    public double myPow(double x, int n) {
        long exponent = Math.abs((long) n);
        double result = 1.0;
        while (exponent > 0) {
            if ((exponent & 1) != 0) result *= x;
            x *= x;
            exponent >>= 1;
        }
        return n < 0 ? 1.0 / result : result;
    }
}
