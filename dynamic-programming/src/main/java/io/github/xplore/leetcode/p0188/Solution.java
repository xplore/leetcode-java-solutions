package io.github.xplore.leetcode.p0188;

import java.util.*;
import java.math.*;

// Approach: if transactions are unlimited, add every rise; otherwise DP with buy/sell states per transaction count.
// Time: O(n * k), Space: O(k).
import java.util.Arrays;
public class Solution {
    public int maxProfit(int maxTransactions, int[] prices) {
        // With at least n/2 transactions allowed it is the same as unlimited transactions.
        if (maxTransactions >= prices.length / 2) {
            int profit = 0;
            for (int priceIndex = 1; priceIndex < prices.length; priceIndex++) {
                profit += Math.max(0, prices[priceIndex] - prices[priceIndex - 1]);
            }
            return profit;
        }
        int[] buy = new int[maxTransactions + 1];
        int[] sell = new int[maxTransactions + 1];
        Arrays.fill(buy, Integer.MIN_VALUE);
        // buy[t] = best balance after the t-th buy, sell[t] = best profit after the t-th sell.
        for (int price : prices) {
            for (int transaction = 1; transaction <= maxTransactions; transaction++) {
                buy[transaction] = Math.max(buy[transaction], sell[transaction - 1] - price);
                sell[transaction] = Math.max(sell[transaction], buy[transaction] + price);
            }
        }
        return sell[maxTransactions];
    }
}
