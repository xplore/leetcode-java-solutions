package io.github.xplore.leetcode.p0067;

import java.util.*;
import java.math.*;

public class Solution {
    public String addBinary(String a, String b) {
        StringBuilder result = new StringBuilder(Math.max(a.length(), b.length()) + 1);
        int i = a.length() - 1, j = b.length() - 1, carry = 0;
        while (i >= 0 || j >= 0 || carry != 0) {
            if (i >= 0) carry += a.charAt(i--) - '0';
            if (j >= 0) carry += b.charAt(j--) - '0';
            result.append(carry & 1);
            carry >>= 1;
        }
        return result.reverse().toString();
    }
}
