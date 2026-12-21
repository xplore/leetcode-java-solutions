// Approach: greedy - collect every positive day-to-day price increase.
// Time: O(n), Space: O(1).
class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        for (int priceIndex = 1; priceIndex < prices.length; priceIndex++) profit += Math.max(0, prices[priceIndex] - prices[priceIndex - 1]);
        return profit;
    }
}