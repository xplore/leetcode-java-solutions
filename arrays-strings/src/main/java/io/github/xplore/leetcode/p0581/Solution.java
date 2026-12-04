package io.github.xplore.leetcode.p0581;

import java.util.*;
import java.math.*;

public class Solution {
 public int findUnsortedSubarray(int[] nums) {
  int n=nums.length,left=0,right=-1,max=nums[0],min=nums[n-1];
  for(int i=0;i<n;i++){
   max=Math.max(max,nums[i]);
   if(nums[i]<max)right=i;
   int j=n-1-i;min=Math.min(min,nums[j]);
   if(nums[j]>min)left=j;
  }
  return right-left+1;
 }
}
