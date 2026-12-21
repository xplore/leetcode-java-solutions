package io.github.xplore.leetcode.p0123;

import java.util.*;
import java.math.*;

// Approach: state machine DP with four running values (best balance after 1st buy, 1st sell, 2nd buy, 2nd sell).
// Time: O(n), Space: O(1).
public class Solution {
    public int maxProfit(int[] prices) {
        int firstBuy = Integer.MIN_VALUE;
        int firstSell = 0;
        int secondBuy = Integer.MIN_VALUE;
        int secondSell = 0;
        for (int price : prices) {
            // Best balance after the first buy (paying the price).
            firstBuy = Math.max(firstBuy, -price);
            // Best profit after the first sell.
            firstSell = Math.max(firstSell, firstBuy + price);
            // Second buy uses the profit already earned.
            secondBuy = Math.max(secondBuy, firstSell - price);
            // Best profit after the second sell.
            secondSell = Math.max(secondSell, secondBuy + price);
        }
        return secondSell;
    }
}
