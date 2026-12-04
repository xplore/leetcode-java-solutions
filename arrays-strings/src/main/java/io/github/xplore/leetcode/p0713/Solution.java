package io.github.xplore.leetcode.p0713;

import java.util.*;
import java.math.*;

public class Solution {
 public int numSubarrayProductLessThanK(int[] nums,int k) {
  if(k<=1)return 0;
  long product=1;int left=0,total=0;
  for(int right=0;right<nums.length;right++){
   product*=nums[right];
   while(product>=k)product/=nums[left++];
   total+=right-left+1;
  }
  return total;
 }
}
