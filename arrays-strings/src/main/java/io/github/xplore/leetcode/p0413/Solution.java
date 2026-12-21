package io.github.xplore.leetcode.p0413;

import java.util.*;
import java.math.*;

// Approach: count arithmetic slices ending at each index: if the last three form a sequence, one more than the previous count.
// Time: O(n), Space: O(1).
public class Solution {
 public int numberOfArithmeticSlices(int[] nums) {
  int ending=0,total=0;
  for(int numIndex=2;numIndex<nums.length;numIndex++){
   // Extends the current arithmetic run.
   if(nums[numIndex]-nums[numIndex-1]==nums[numIndex-1]-nums[numIndex-2])ending++;
   else ending=0;
   total+=ending;
  }
  return total;
 }
}
