package io.github.xplore.leetcode.p0532;

import java.util.*;
import java.math.*;

// Approach: sort and use two pointers; skip duplicate left values and look for right with nums[right] - nums[left] == k.
// Time: O(n log n), Space: O(1).
public class Solution {
 public int findPairs(int[] nums,int diff) {
  Arrays.sort(nums);int count=0,right=1;
  for(int left=0;left<nums.length;left++){
   // Skip duplicates of the left value so each pair counts once.
   if(left>0 && nums[left]==nums[left-1])continue;
   right=Math.max(right,left+1);
   while(right<nums.length && (long)nums[right]-nums[left]<diff)right++;
   if(right<nums.length && (long)nums[right]-nums[left]==diff)count++;
  }
  return count;
 }
}
