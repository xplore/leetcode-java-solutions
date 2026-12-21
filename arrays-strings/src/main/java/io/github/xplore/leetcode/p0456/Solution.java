package io.github.xplore.leetcode.p0456;

import java.util.*;
import java.math.*;

// Approach: monotonic stack scanning from the right, kept in the array's tail. 'middle' is the best candidate for the '2' of the pattern.
// A value smaller than 'middle' completes the '1' of a 132 pattern.
// Time: O(n), Space: O(1).
public class Solution {
 public boolean find132pattern(int[] nums) {
  int top=nums.length,middle=Integer.MIN_VALUE;
  for(int index=nums.length-1;index>=0;index--){
   int value=nums[index];
   // Found a '1' smaller than the '2' that has a bigger '3' after it.
   if(value<middle)return true;
   // Pop smaller values: they become the candidate for '2'.
   while(top<nums.length && value>nums[top])middle=nums[top++];
   nums[--top]=value;
  }
  return false;
 }
}
