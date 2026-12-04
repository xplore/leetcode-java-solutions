package io.github.xplore.leetcode.p0494;

import java.util.*;
import java.math.*;

public class Solution {
 public int findTargetSumWays(int[] nums,int target) {
  int total=0;for(int value:nums)total+=value;
  target=Math.abs(target);
  if(target>total || ((total-target)&1)!=0)return 0;
  int goal=(total-target)/2;
  int[] dp=new int[goal+1];dp[0]=1;
  for(int value:nums)
   for(int sum=goal;sum>=value;sum--)dp[sum]+=dp[sum-value];
  return dp[goal];
 }
}
