package io.github.xplore.leetcode.p0964;

import java.util.*;
import java.math.*;

// Approach: digit DP in base x. For each digit track the cheapest cost with no carry (pos) and with a borrow/carry (neg), where each digit position costs 'count' operators per unit.
// Time: O(log target), Space: O(1).
public class Solution {
    public int leastOpsExpressTarget(int base, int target) {
        long pos = 0, neg = 0;
        int count = 0;
        long otherTarget = target;
        while (otherTarget > 0) {
            // Current base-x digit of the target.
            int cur = (int) (otherTarget % base);
            otherTarget /= base;
            if (count == 0) {
                // Lowest digit: x/x costs 2 operators per unit.
                pos = cur * 2;
                neg = (base - cur) * 2;
            } else {
                // Either use the digit as is, or round up and subtract the complement.
                long pos2 = Math.min(cur * count + pos, (cur + 1) * count + neg);
                long neg2 = Math.min((base - cur) * count + pos, (base - cur - 1) * count + neg);
                pos = pos2;
                neg = neg2;
            }
            count++;
        }
        return (int) (Math.min(pos, count + neg) - 1);
    }
}
