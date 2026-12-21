package io.github.xplore.leetcode.p0698;

import java.util.*;
import java.math.*;

// Approach: bitmask DFS with memoisation of failed masks. Fill one bucket at a time up to the target sum, skipping repeated values at the same level.
// Time: O(2^n * n), Space: O(2^n).
public class Solution {
 public boolean canPartitionKSubsets(int[] nums,int subsetCount) {
  int total=0;for(int value:nums)total+=value;
  if(total%subsetCount!=0)return false;
  // Each subset must sum to total / k.
  Arrays.sort(nums);int target=total/subsetCount;
  if(nums[nums.length-1]>target)return false;
  return search(nums,0,0,target,new boolean[1<<nums.length]);
 }
 private boolean search(int[] nums,int used,int current,int target,boolean[] failed){
  // All numbers used: success.
  if(used==failed.length-1)return true;
  if(failed[used])return false;
  int previous=-1;
  for(int index=nums.length-1;index>=0;index--){
   int bit=1<<index;
   // Skip used numbers, repeated attempts of the same value and overflows.
   if((used&bit)!=0 || nums[index]==previous || current+nums[index]>target)continue;
   int next=current+nums[index];
   if(search(nums,used|bit,next==target?0:next,target,failed))return true;
   previous=nums[index];
   // If the first number of a bucket fails, the arrangement cannot succeed.
   if(current==0)break;
  }
  failed[used]=true;return false;
 }
}
