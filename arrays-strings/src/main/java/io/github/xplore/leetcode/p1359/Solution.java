package io.github.xplore.leetcode.p1359;

import java.util.*;
import java.math.*;

// Approach: inserting the i-th order (pickup then delivery) into 2(i-1) existing slots gives i*(2i-1) ways; multiply them all.
// Time: O(n), Space: O(1).
public class Solution {
    public int countOrders(int count) {
        final long MOD = 1_000_000_007L;
        long right = 1;
        for (int index = 2; index <= count; index++) {
            right = right * ((long) index * (2L * index - 1) % MOD) % MOD;
        }
        return (int) right;
    }
}
