package io.github.xplore.leetcode.p0565;

import java.util.*;
import java.math.*;

// Approach: follow each cycle of the permutation, marking visited entries by bit-flipping them (restored at the end).
// Time: O(n), Space: O(1).
public class Solution {
 public int arrayNesting(int[] nums) {
  int best=0;
  for(int start=0;start<nums.length;start++){
   int current=start,length=0;
   // Walk the cycle until an already visited (negative) entry.
   while(nums[current]>=0){
    int next=nums[current];nums[current]=~next;current=next;length++;
   }
   best=Math.max(best,length);
  }
  // Restore the original array.
  for(int numIndex=0;numIndex<nums.length;numIndex++)nums[numIndex]=~nums[numIndex];
  return best;
 }
}
