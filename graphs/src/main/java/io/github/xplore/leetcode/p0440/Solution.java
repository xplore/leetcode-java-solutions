package io.github.xplore.leetcode.p0440;

import java.util.*;
import java.math.*;

public class Solution {
    public int findKthNumber(int n, int k) {
        int prefix = 1;
        k--;
        while (k > 0) {
            long first = prefix, next = prefix + 1L, count = 0;
            while (first <= n) {
                count += Math.min(n + 1L, next) - first;
                first *= 10;
                next *= 10;
            }
            if (count <= k) {
                prefix++;
                k -= (int) count;
            } else {
                prefix *= 10;
                k--;
            }
        }
        return prefix;
    }
}
