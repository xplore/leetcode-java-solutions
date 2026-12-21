package io.github.xplore.leetcode.p0494;

import java.util.*;
import java.math.*;

// Approach: reduce to subset-sum: a subset with sum (total - target) / 2 gets the minus sign. Count subsets with a 1-D DP.
// Time: O(n * sum), Space: O(sum).
public class Solution {
 public int findTargetSumWays(int[] nums,int target) {
  int total=0;for(int value:nums)total+=value;
  target=Math.abs(target);
  // (total - target) must be non-negative and even.
  if(target>total || ((total-target)&1)!=0)return 0;
  int goal=(total-target)/2;
  int[] memo=new int[goal+1];memo[0]=1;
  // 0/1 knapsack counting.
  for(int value:nums)
   for(int sum=goal;sum>=value;sum--)memo[sum]+=memo[sum-value];
  return memo[goal];
 }
}
