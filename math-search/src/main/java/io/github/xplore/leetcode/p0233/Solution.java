package io.github.xplore.leetcode.p0233;

import java.util.*;
import java.math.*;

// Approach: count the 1s digit position by digit position.
// For each place value, full cycles contribute 'place' ones each, plus a partial cycle.
// Time: O(log n), Space: O(1).
public class Solution {
    public int countDigitOne(int number) {
        long total = 0;
        for (long place = 1; place <= number; place *= 10) {
            long cycles = number / (place * 10);
            long remainder = number % (place * 10);
            // Full cycles + the ones in the final partial cycle.
            total += cycles * place + Math.min(place, Math.max(0, remainder - place + 1));
        }
        return (int) total;
    }
}
