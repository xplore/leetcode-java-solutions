package io.github.xplore.leetcode.p0273;

import java.util.*;
import java.math.*;

public class Solution {
    private static final String[] SMALL = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
    private static final String[] TENS = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
    public String numberToWords(int num) {
        if (num == 0) return "Zero";
        StringBuilder result = new StringBuilder();
        int[] divisors = {1000000000, 1000000, 1000, 1};
        String[] scales = {"Billion", "Million", "Thousand", ""};
        for (int i = 0; i < divisors.length; i++) {
            int group = num / divisors[i];
            num %= divisors[i];
            if (group == 0) continue;
            if (group >= 100) {
                append(result, SMALL[group / 100]);
                append(result, "Hundred");
                group %= 100;
            }
            if (group >= 20) {
                append(result, TENS[group / 10]);
                group %= 10;
            }
            if (group > 0) append(result, SMALL[group]);
            if (!scales[i].isEmpty()) append(result, scales[i]);
        }
        return result.toString();
    }
    private void append(StringBuilder result, String word) {
        if (result.length() > 0) result.append(' ');
        result.append(word);
    }
}
