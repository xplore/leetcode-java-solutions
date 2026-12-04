package io.github.xplore.leetcode.p0714;

import java.util.*;
import java.math.*;

public class Solution {
 public int maxProfit(int[] prices,int fee) {
  int cash=0,holding=-prices[0];
  for(int i=1;i<prices.length;i++){
   int previousCash=cash;
   cash=Math.max(cash,holding+prices[i]-fee);
   holding=Math.max(holding,previousCash-prices[i]);
  }
  return cash;
 }
}
