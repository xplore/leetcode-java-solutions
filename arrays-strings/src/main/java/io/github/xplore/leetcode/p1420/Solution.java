package io.github.xplore.leetcode.p1420;

import java.util.*;
import java.math.*;

// Approach: DP over array length where state is (current maximum value, search cost so far).
// Appending a value not above the maximum keeps the state; appending a new larger maximum adds one to the cost.
// Prefix sums over smaller maximums make each step O(1) per state.
// Time: O(n * m * k), Space: O(m * k)
public class Solution {
    public int numOfArrays(int n, int m, int k) {
        final int modulo = 1_000_000_007;
        int arrayLength = n;
        int maxValue = m;
        int targetCost = k;
        if (targetCost == 0) {
            return 0;
        }

        // ways[maximum][cost] for arrays of the current length; length 1 has one array per maximum
        long[][] ways = new long[maxValue + 1][targetCost + 1];
        for (int maximum = 1; maximum <= maxValue; maximum++) {
            ways[maximum][1] = 1;
        }

        for (int length = 2; length <= arrayLength; length++) {
            long[][] nextWays = new long[maxValue + 1][targetCost + 1];
            for (int cost = 1; cost <= targetCost; cost++) {
                // Running sum of ways over all smaller maximums with the previous cost
                long smallerMaximumSum = 0;
                for (int maximum = 1; maximum <= maxValue; maximum++) {
                    // Append a value at most maximum: cost unchanged
                    long keepMaximum = ways[maximum][cost] * maximum % modulo;
                    // Append a new maximum: cost grows by one, previous maximum was smaller
                    long newMaximum = cost > 1 ? smallerMaximumSum : 0;
                    nextWays[maximum][cost] = (keepMaximum + newMaximum) % modulo;
                    if (cost > 1) {
                        // Prepare the sum for larger maximums using the previous cost level
                        smallerMaximumSum = (smallerMaximumSum + ways[maximum][cost - 1]) % modulo;
                    }
                }
            }
            ways = nextWays;
        }

        // Add up every maximum that reaches the target cost
        long answer = 0;
        for (int maximum = 1; maximum <= maxValue; maximum++) {
            answer += ways[maximum][targetCost];
        }
        return (int) (answer % modulo);
    }
}
