package io.github.xplore.leetcode.p0043;

import java.util.*;
import java.math.*;

public class Solution {
    public String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) return "0";
        int[] digits = new int[num1.length() + num2.length()];
        for (int i = num1.length() - 1; i >= 0; i--) {
            for (int j = num2.length() - 1; j >= 0; j--) {
                int sum = digits[i + j + 1] + (num1.charAt(i) - '0') * (num2.charAt(j) - '0');
                digits[i + j + 1] = sum % 10;
                digits[i + j] += sum / 10;
            }
        }
        StringBuilder result = new StringBuilder(digits.length);
        int start = digits[0] == 0 ? 1 : 0;
        for (int i = start; i < digits.length; i++) result.append(digits[i]);
        return result.toString();
    }
}
