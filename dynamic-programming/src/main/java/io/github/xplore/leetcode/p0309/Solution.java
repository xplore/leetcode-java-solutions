package io.github.xplore.leetcode.p0309;

import java.util.*;
import java.math.*;

public class Solution {
    public int maxProfit(int[] prices) {
        int holding = -prices[0], sold = 0, resting = 0;
        for (int i = 1; i < prices.length; i++) {
            int previousSold = sold;
            sold = holding + prices[i];
            holding = Math.max(holding, resting - prices[i]);
            resting = Math.max(resting, previousSold);
        }
        return Math.max(sold, resting);
    }
}
