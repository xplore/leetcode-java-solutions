package io.github.xplore.leetcode.p0818;

import java.util.*;
import java.math.*;

// Approach: DP on the target distance. If target = 2^k - 1, k accelerations suffice. Otherwise either overshoot and come back,
// or stop before the target after (k-1) accelerations, reverse, go back some distance, and reverse again.
// Time: O(n log n), Space: O(n).
public class Solution {
    public int racecar(int target) {
        int[] memo = new int[target + 1];
        for (int position = 1; position <= target; position++) {
            // Bit length of the target.
            int bitLength = 32 - Integer.numberOfLeadingZeros(position);
            if (position == (1 << bitLength) - 1) {
                memo[position] = bitLength;
                continue;
            }
            // Option 1: pass the target with all accelerations, then reverse.
            int best = bitLength + 1 + memo[(1 << bitLength) - 1 - position];
            for (int innerIndex = 0; innerIndex < bitLength - 1; innerIndex++) {
                // Option 2: stop before the target, back off by 2^j - 1, then continue.
                int cand = (bitLength - 1) + innerIndex + 2 + memo[position - (1 << (bitLength - 1)) + (1 << innerIndex)];
                if (cand < best) best = cand;
            }
            memo[position] = best;
        }
        return memo[target];
    }
}
