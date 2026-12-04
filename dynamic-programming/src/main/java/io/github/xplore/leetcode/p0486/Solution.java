package io.github.xplore.leetcode.p0486;

import java.util.*;
import java.math.*;

public class Solution {
 public boolean predictTheWinner(int[] nums) {
  int n=nums.length;
  if((n&1)==0)return true;
  int[] dp=nums.clone();
  for(int left=n-2;left>=0;left--)
   for(int right=left+1;right<n;right++)
    dp[right]=Math.max(nums[left]-dp[right],nums[right]-dp[right-1]);
  return dp[n-1]>=0;
 }
}
