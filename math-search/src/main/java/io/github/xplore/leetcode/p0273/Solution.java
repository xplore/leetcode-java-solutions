package io.github.xplore.leetcode.p0273;

import java.util.*;
import java.math.*;

// Approach: split the number into groups of three digits (billions, millions, thousands, units) and spell each group.
// Time: O(1), Space: O(1).
public class Solution {
    private static final String[] SMALL = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
    private static final String[] TENS = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
    public String numberToWords(int num) {
        if (num == 0) return "Zero";
        StringBuilder result = new StringBuilder();
        int[] divisors = {1000000000, 1000000, 1000, 1};
        String[] scales = {"Billion", "Million", "Thousand", ""};
        // Handle each group of three digits with its scale word.
        for (int divisorIndex = 0; divisorIndex < divisors.length; divisorIndex++) {
            int group = num / divisors[divisorIndex];
            num %= divisors[divisorIndex];
            if (group == 0) continue;
            // Hundreds digit.
            if (group >= 100) {
                append(result, SMALL[group / 100]);
                append(result, "Hundred");
                group %= 100;
            }
            // Tens (20-99) or the 1-19 words below.
            if (group >= 20) {
                append(result, TENS[group / 10]);
                group %= 10;
            }
            // Remaining 1-19 and then the scale name (Thousand, Million, ...).
            if (group > 0) append(result, SMALL[group]);
            if (!scales[divisorIndex].isEmpty()) append(result, scales[divisorIndex]);
        }
        return result.toString();
    }
    private void append(StringBuilder result, String word) {
        if (result.length() > 0) result.append(' ');
        result.append(word);
    }
}
