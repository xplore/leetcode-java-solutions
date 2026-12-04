package io.github.xplore.leetcode.p0377;

import java.util.*;
import java.math.*;

public class Solution {
 public int combinationSum4(int[] nums,int target) {
  Arrays.sort(nums);
  int[] dp=new int[target+1];dp[0]=1;
  for(int sum=1;sum<=target;sum++){
   long ways=0;
   for(int x:nums){
    if(x>sum)break;
    ways+=dp[sum-x];
    if(ways>=Integer.MAX_VALUE){ways=Integer.MAX_VALUE;break;}
   }
   dp[sum]=(int)ways;
  }
  return dp[target];
 }
}
