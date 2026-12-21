package io.github.xplore.leetcode.p0398;

import java.util.*;
import java.math.*;

// Approach: reservoir sampling over the positions of the target; each match replaces the choice with probability 1/count.
// Time: O(n) per pick, Space: O(1).
public class Solution {
 private final int[] nums;
 private final java.util.Random random=new java.util.Random();
 public Solution(int[] nums){this.nums=nums;}
 public int pick(int target){
  int selected=-1,count=0;
  for(int numIndex=0;numIndex<nums.length;numIndex++)
   // The count-th match is chosen with probability 1/count.
   if(nums[numIndex]==target && random.nextInt(++count)==0)selected=numIndex;
  return selected;
 }
}
