package io.github.xplore.leetcode.p0462;

import java.util.*;
import java.math.*;

// Approach: the sum of distances is minimal at the median. Find the median with quickselect (three-way partition) and add up |value - median|.
// Time: O(n) average, Space: O(1).
public class Solution {
 public int minMoves2(int[] nums) {
  int low=0,high=nums.length-1,target=nums.length/2;
  java.util.Random random=new java.util.Random();
  while(low<high){
   // Three-way partition around a random pivot.
   int pivot=nums[low+random.nextInt(high-low+1)],lessEnd=low,index=low,greaterStart=high;
   while(index<=greaterStart){
    if(nums[index]<pivot)swap(nums,index++,lessEnd++);
    else if(nums[index]>pivot)swap(nums,index,greaterStart--);
    else index++;
   }
   // Keep only the part containing the middle index.
   if(target<lessEnd)high=lessEnd-1;
   else if(target>greaterStart)low=greaterStart+1;
   else break;
  }
  // Sum the distances to the median.
  long moves=0;int median=nums[target];
  for(int value:nums)moves+=Math.abs((long)value-median);
  return (int)moves;
 }
 private void swap(int[] firstValues,int index,int innerIndex){int target=firstValues[index];firstValues[index]=firstValues[innerIndex];firstValues[innerIndex]=target;}
}
