package io.github.xplore.leetcode.p0793;

import java.util.*;
import java.math.*;

public class Solution {
    public int preimageSizeFZF(int k) {
        long lo = 0, hi = 5L * k + 5;
        while (lo < hi) {
            long mid = (lo + hi) >>> 1;
            if (zeros(mid) >= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return zeros(lo) == k ? 5 : 0;
    }

    private long zeros(long x) {
        long count = 0;
        while (x > 0) {
            x /= 5;
            count += x;
        }
        return count;
    }
}
