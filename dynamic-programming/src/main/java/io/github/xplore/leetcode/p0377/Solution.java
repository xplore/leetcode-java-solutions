package io.github.xplore.leetcode.p0377;

import java.util.*;
import java.math.*;

// Approach: DP over targets; memo[s] = number of ordered sequences summing to s. Results are capped at Integer.MAX_VALUE.
// Time: O(target * n), Space: O(target).
public class Solution {
 public int combinationSum4(int[] nums,int target) {
  Arrays.sort(nums);
  int[] memo=new int[target+1];memo[0]=1;
  for(int sum=1;sum<=target;sum++){
   long ways=0;
   for(int num:nums){
    // nums is sorted, so larger numbers can be skipped early.
    if(num>sum)break;
    ways+=memo[sum-num];
    // Cap the value to avoid overflow.
    if(ways>=Integer.MAX_VALUE){ways=Integer.MAX_VALUE;break;}
   }
   memo[sum]=(int)ways;
  }
  return memo[target];
 }
}
