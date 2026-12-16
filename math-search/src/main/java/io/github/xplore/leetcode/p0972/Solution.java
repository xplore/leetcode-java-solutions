package io.github.xplore.leetcode.p0972;

import java.util.*;
import java.math.*;

public class Solution {
    private static final long[] POW = {1L, 10L, 100L, 1000L, 10000L, 100000L};

    // returns {numerator, denominator}
    private long[] parse(String s) {
        int dot = s.indexOf('.');
        if (dot < 0) return new long[]{Long.parseLong(s), 1L};
        long intPart = Long.parseLong(s.substring(0, dot));
        String frac = s.substring(dot + 1);
        int open = frac.indexOf('(');
        String nonRep = open < 0 ? frac : frac.substring(0, open);
        String rep = open < 0 ? "" : frac.substring(open + 1, frac.length() - 1);
        int a = nonRep.length(), b = rep.length();
        long num = intPart, den = 1;
        if (a > 0) {
            num = intPart * POW[a] + Long.parseLong(nonRep);
            den = POW[a];
        }
        if (b > 0) {
            long repVal = Long.parseLong(rep);
            long repDen = POW[b] - 1;
            // value = (num/den) + repVal / (10^a * repDen)
            long d2 = den * repDen;
            num = num * repDen + repVal;
            den = d2;
        }
        return new long[]{num, den};
    }

    public boolean isRationalEqual(String s, String t) {
        long[] x = parse(s), y = parse(t);
        return x[0] * y[1] == y[0] * x[1];
    }
}
