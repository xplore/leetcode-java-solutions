package io.github.xplore.leetcode.p0532;

import java.util.*;
import java.math.*;

public class Solution {
 public int findPairs(int[] nums,int k) {
  Arrays.sort(nums);int count=0,right=1;
  for(int left=0;left<nums.length;left++){
   if(left>0 && nums[left]==nums[left-1])continue;
   right=Math.max(right,left+1);
   while(right<nums.length && (long)nums[right]-nums[left]<k)right++;
   if(right<nums.length && (long)nums[right]-nums[left]==k)count++;
  }
  return count;
 }
}
