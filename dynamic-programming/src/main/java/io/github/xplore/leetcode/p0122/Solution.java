package io.github.xplore.leetcode.p0122;

import java.util.*;
import java.math.*;

// Approach: greedy - collect every positive day-to-day price increase.
// Time: O(n), Space: O(1).
public class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        for (int priceIndex = 1; priceIndex < prices.length; priceIndex++) profit += Math.max(0, prices[priceIndex] - prices[priceIndex - 1]);
        return profit;
    }
}
