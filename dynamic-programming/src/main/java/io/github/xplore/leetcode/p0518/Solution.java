package io.github.xplore.leetcode.p0518;

import java.util.*;
import java.math.*;

public class Solution {
 public int change(int amount,int[] coins) {
  int[] ways=new int[amount+1];ways[0]=1;
  for(int coin:coins)
   for(int sum=coin;sum<=amount;sum++)
    ways[sum]=(int)Math.min(Integer.MAX_VALUE,(long)ways[sum]+ways[sum-coin]);
  return ways[amount];
 }
}
