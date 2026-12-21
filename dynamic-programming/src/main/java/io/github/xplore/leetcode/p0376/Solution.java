package io.github.xplore.leetcode.p0376;

import java.util.*;
import java.math.*;

// Approach: greedy DP with two values - the longest wiggle ending with an up step and ending with a down step.
// Time: O(n), Space: O(1).
public class Solution {
 public int wiggleMaxLength(int[] nums) {
  int upLength=1,down=1;
  for(int numIndex=1;numIndex<nums.length;numIndex++){
   if(nums[numIndex]>nums[numIndex-1])upLength=down+1;
   else if(nums[numIndex]<nums[numIndex-1])down=upLength+1;
  }
  return Math.max(upLength,down);
 }
}
