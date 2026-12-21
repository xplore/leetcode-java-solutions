package io.github.xplore.leetcode.p0368;

import java.util.*;
import java.math.*;

// Approach: sort, then DP where length[i] = size of the largest divisible subset ending at nums[i].
// After finding the best end index, rebuild the subset by walking backwards.
// Time: O(n^2), Space: O(n).
public class Solution {
 public List<Integer> largestDivisibleSubset(int[] nums) {
  Arrays.sort(nums);
  int numsLength=nums.length,best=0;
  int[] length=new int[numsLength];
  for(int numsIndex=0;numsIndex<numsLength;numsIndex++){
   length[numsIndex]=1;
   // Check earlier numbers that divide nums[i] for a longer chain.
   for(int innerIndex=numsIndex-1;innerIndex>=0;innerIndex--)
    if(length[innerIndex]>=length[numsIndex] && nums[numsIndex]%nums[innerIndex]==0)length[numsIndex]=length[innerIndex]+1;
   if(length[numsIndex]>length[best])best=numsIndex;
  }
  List<Integer> result=new ArrayList<>(length[best]);
  // Reconstruct the subset from the end.
  int remaining=length[best],last=nums[best];
  for(int index=best;index>=0 && remaining>0;index--)
   if(length[index]==remaining && last%nums[index]==0){
    result.add(nums[index]);last=nums[index];remaining--;
   }
  return result;
 }
}
