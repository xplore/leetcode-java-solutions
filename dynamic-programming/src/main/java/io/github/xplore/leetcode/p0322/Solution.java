package io.github.xplore.leetcode.p0322;

import java.util.*;
import java.math.*;

import java.util.Arrays;
public class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] best = new int[amount + 1];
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
