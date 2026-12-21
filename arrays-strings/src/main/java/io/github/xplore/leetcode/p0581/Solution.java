package io.github.xplore.leetcode.p0581;

import java.util.*;
import java.math.*;

// Approach: one pass from each side. From the left, the last index smaller than the running maximum is the right end;
// from the right, the last index larger than the running minimum is the left end.
// Time: O(n), Space: O(1).
public class Solution {
 public int findUnsortedSubarray(int[] nums) {
  int numsLength=nums.length,left=0,right=-1,max=nums[0],min=nums[numsLength-1];
  for(int numsIndex=0;numsIndex<numsLength;numsIndex++){
   max=Math.max(max,nums[numsIndex]);
   // Out of order relative to the max on the left: the unsorted range reaches at least here.
   if(nums[numsIndex]<max)right=numsIndex;
   int innerIndex=numsLength-1-numsIndex;min=Math.min(min,nums[innerIndex]);
   // Out of order relative to the min on the right.
   if(nums[innerIndex]>min)left=innerIndex;
  }
  return right-left+1;
 }
}
