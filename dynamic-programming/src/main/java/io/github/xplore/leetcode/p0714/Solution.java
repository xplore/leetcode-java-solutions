package io.github.xplore.leetcode.p0714;

import java.util.*;
import java.math.*;

// Approach: two-state DP: cash (not holding) and holding (own a stock); the fee is paid when selling.
// Time: O(n), Space: O(1).
public class Solution {
 public int maxProfit(int[] prices,int fee) {
  int cash=0,holding=-prices[0];
  for(int priceIndex=1;priceIndex<prices.length;priceIndex++){
   int previousCash=cash;
   cash=Math.max(cash,holding+prices[priceIndex]-fee);
   holding=Math.max(holding,previousCash-prices[priceIndex]);
  }
  return cash;
 }
}
