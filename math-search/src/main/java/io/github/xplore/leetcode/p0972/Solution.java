package io.github.xplore.leetcode.p0972;

import java.util.*;
import java.math.*;

// Approach: convert each decimal (with optional repeating part) to an exact fraction and compare by cross-multiplication.
// Repeating part: add repeat / ((10^len - 1) * 10^nonRepeatingLen).
// Time: O(1), Space: O(1).
public class Solution {
    private static final long[] POW = {1L, 10L, 100L, 1000L, 10000L, 100000L};

    // returns {numerator, denominator}
    private long[] parse(String text) {
        // No dot: a whole number.
        int dot = text.indexOf('.');
        if (dot < 0) return new long[]{Long.parseLong(text), 1L};
        long intPart = Long.parseLong(text.substring(0, dot));
        String frac = text.substring(dot + 1);
        int open = frac.indexOf('(');
        String nonRep = open < 0 ? frac : frac.substring(0, open);
        String rep = open < 0 ? "" : frac.substring(open + 1, frac.length() - 1);
        int nonRepLength = nonRep.length(), repLength = rep.length();
        long num = intPart, den = 1;
        if (nonRepLength > 0) {
            num = intPart * POW[nonRepLength] + Long.parseLong(nonRep);
            den = POW[nonRepLength];
        }
        // Repeating part adds rep / (10^len - 1) scaled by the non-repeating denominator.
        if (repLength > 0) {
            long repVal = Long.parseLong(rep);
            long repDen = POW[repLength] - 1;
            // value = (num/den) + repVal / (10^a * repDen)
            long newDenominator = den * repDen;
            num = num * repDen + repVal;
            den = newDenominator;
        }
        return new long[]{num, den};
    }

    public boolean isRationalEqual(String text, String otherText) {
        long[] values = parse(text), otherValues = parse(otherText);
        return values[0] * otherValues[1] == otherValues[0] * values[1];
    }
}
