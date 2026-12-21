package io.github.xplore.leetcode.p0540;

import java.util.*;
import java.math.*;

// Approach: binary search on pairs. Before the single element pairs start at even indices; after it they start at odd indices.
// Time: O(log n), Space: O(1).
public class Solution {
 public int singleNonDuplicate(int[] nums) {
  int low=0,high=nums.length-1;
  while(low<high){
   // Force mid to be even so it is the start of a pair.
   int mid=(low+high)>>>1;mid&=~1;
   // Pair intact: the single element is to the right.
   if(nums[mid]==nums[mid+1])low=mid+2;else high=mid;
  }
  return nums[low];
 }
}
