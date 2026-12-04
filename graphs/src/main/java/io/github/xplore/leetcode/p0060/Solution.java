package io.github.xplore.leetcode.p0060;

import java.util.*;
import java.math.*;

public class Solution {
    public String getPermutation(int n, int k) {
        int factorial = 1;
        for (int i = 2; i <= n; i++) factorial *= i;
        int used = 0;
        StringBuilder result = new StringBuilder(n);
        k--;
        for (int remaining = n; remaining > 0; remaining--) {
            factorial /= remaining;
            int rank = k / factorial;
            k %= factorial;
            for (int digit = 1; digit <= n; digit++) {
                if ((used & (1 << digit)) != 0) continue;
                if (rank-- == 0) {
                    result.append(digit);
                    used |= 1 << digit;
                    break;
                }
            }
        }
        return result.toString();
    }
}
