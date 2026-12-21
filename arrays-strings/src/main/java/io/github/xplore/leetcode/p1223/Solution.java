package io.github.xplore.leetcode.p1223;

import java.util.*;
import java.math.*;

// Approach: table[i][d] = sequences of length i ending in face d. Start from all sequences of length i-1, then remove those that would create a run longer than rollMax[d].
// Time: O(6n), Space: O(n).
public class Solution {
    public int dieSimulator(int count, int[] rollMax) {
        final int MOD = 1_000_000_007;
        // table[i][d] = number of valid sequences of length i that end with face d.
        long[][] table = new long[count + 1][6];
        long[] total = new long[count + 1];
        total[0] = 1;
        for (int index = 1; index <= count; index++) {
            long sum = 0;
            for (int innerIndex = 0; innerIndex < 6; innerIndex++) {
                // Every sequence of length i-1 can be extended with face d.
                long toNode = total[index - 1];
                int position = index - rollMax[innerIndex] - 1;
                // Remove sequences whose last rollMax[d]+1 rolls would all be d.
                if (position == 0) toNode -= 1;
                else if (position > 0) toNode -= total[position] - table[position][innerIndex];
                toNode %= MOD;
                if (toNode < 0) toNode += MOD;
                table[index][innerIndex] = toNode;
                // total[i] = sum over all last faces.
                sum += toNode;
            }
            total[index] = sum % MOD;
        }
        return (int) total[count];
    }
}
