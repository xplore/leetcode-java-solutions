package io.github.xplore.leetcode.p0322;

import java.util.*;
import java.math.*;

// Approach: unbounded knapsack DP; best[v] = fewest coins to make value v.
// Time: O(amount * coins), Space: O(amount).
import java.util.Arrays;
public class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] best = new int[amount + 1];
        // amount + 1 acts as infinity.
        Arrays.fill(best, amount + 1);
        best[0] = 0;
        for (int coin : coins) {
            for (int value = coin; value <= amount; value++) {
                best[value] = Math.min(best[value], best[value - coin] + 1);
            }
        }
        return best[amount] > amount ? -1 : best[amount];
    }
}
