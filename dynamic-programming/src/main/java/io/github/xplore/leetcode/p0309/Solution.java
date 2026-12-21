package io.github.xplore.leetcode.p0309;

import java.util.*;
import java.math.*;

// Approach: state machine DP with three states: holding a stock, just sold (cooldown next), resting (free to buy).
// Time: O(n), Space: O(1).
public class Solution {
    public int maxProfit(int[] prices) {
        int holding = -prices[0], sold = 0, resting = 0;
        for (int priceIndex = 1; priceIndex < prices.length; priceIndex++) {
            // Compute the new states from the previous day's states.
            int previousSold = sold;
            sold = holding + prices[priceIndex];
            holding = Math.max(holding, resting - prices[priceIndex]);
            resting = Math.max(resting, previousSold);
        }
        return Math.max(sold, resting);
    }
}
