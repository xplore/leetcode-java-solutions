package io.github.xplore.leetcode.p0396;

import java.util.*;
import java.math.*;

// Approach: rotating by one changes F by sum - n * (the element that wraps around), so each rotation is O(1).
// Time: O(n), Space: O(1).
public class Solution {
 public int maxRotateFunction(int[] nums) {
  long sum=0,score=0;
  for(int numIndex=0;numIndex<nums.length;numIndex++){sum+=nums[numIndex];score+=(long)numIndex*nums[numIndex];}
  long best=score;
  for(int index=nums.length-1;index>0;index--){
   // F(next) = F(current) + sum - n * nums[index].
   score+=sum-(long)nums.length*nums[index];
   best=Math.max(best,score);
  }
  return (int)best;
 }
}
