package io.github.xplore.leetcode.p1359;

import java.util.*;
import java.math.*;

public class Solution {
    public int countOrders(int n) {
        final long MOD = 1_000_000_007L;
        long r = 1;
        for (int i = 2; i <= n; i++) {
            r = r * ((long) i * (2L * i - 1) % MOD) % MOD;
        }
        return (int) r;
    }
}
