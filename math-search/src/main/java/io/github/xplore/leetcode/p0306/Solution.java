package io.github.xplore.leetcode.p0306;

import java.util.*;
import java.math.*;

public class Solution {
    public boolean isAdditiveNumber(String num) {
        int n = num.length();
        for (int firstEnd = 1; firstEnd <= n / 2; firstEnd++) {
            if (firstEnd > 1 && num.charAt(0) == '0') break;
            for (int secondEnd = firstEnd + 1; n - secondEnd >= Math.max(firstEnd, secondEnd - firstEnd); secondEnd++) {
                if (secondEnd > firstEnd + 1 && num.charAt(firstEnd) == '0') break;
                String first = num.substring(0, firstEnd), second = num.substring(firstEnd, secondEnd);
                int position = secondEnd;
                while (position < n) {
                    String sum = add(first, second);
                    if (!num.startsWith(sum, position)) break;
                    position += sum.length();
                    first = second;
                    second = sum;
                }
                if (position == n) return true;
            }
        }
        return false;
    }
    private String add(String a, String b) {
        StringBuilder result = new StringBuilder();
        int i = a.length() - 1, j = b.length() - 1, carry = 0;
        while (i >= 0 || j >= 0 || carry != 0) {
            if (i >= 0) carry += a.charAt(i--) - '0';
            if (j >= 0) carry += b.charAt(j--) - '0';
            result.append(carry % 10);
            carry /= 10;
        }
        return result.reverse().toString();
    }
}
