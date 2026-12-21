package io.github.xplore.leetcode.p0264;

import java.util.*;
import java.math.*;

// Approach: three pointers (for multiples of 2, 3 and 5) generate the ugly numbers in increasing order.
// Each step takes the smallest candidate and advances every pointer that produced it.
// Time: O(n), Space: O(n).
public class Solution {
    public int nthUglyNumber(int nth) {
        int[] values = new int[nth];
        values[0] = 1;
        // Pointers into the list for the next multiples of 2, 3 and 5.
        int two = 0, three = 0, five = 0;
        for (int index = 1; index < nth; index++) {
            // Next candidates from each prime.
            long first = 2L * values[two], second = 3L * values[three], fiveMultiple = 5L * values[five];
            long next = Math.min(first, Math.min(second, fiveMultiple));
            values[index] = (int) next;
            // Advance every pointer that produced the chosen value (avoids duplicates).
            if (next == first) two++;
            if (next == second) three++;
            if (next == fiveMultiple) five++;
        }
        return values[nth - 1];
    }
}
