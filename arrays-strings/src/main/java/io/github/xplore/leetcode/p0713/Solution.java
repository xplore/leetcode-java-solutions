package io.github.xplore.leetcode.p0713;

import java.util.*;
import java.math.*;

// Approach: sliding window; shrink from the left while the product is >= k; every window ending at 'right' adds right - left + 1 subarrays.
// Time: O(n), Space: O(1).
public class Solution {
 public int numSubarrayProductLessThanK(int[] nums,int bound) {
  if(bound<=1)return 0;
  long product=1;int left=0,total=0;
  for(int right=0;right<nums.length;right++){
   product*=nums[right];
   while(product>=bound)product/=nums[left++];
   total+=right-left+1;
  }
  return total;
 }
}
