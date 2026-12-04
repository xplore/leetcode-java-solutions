package io.github.xplore.leetcode.p0413;

import java.util.*;
import java.math.*;

public class Solution {
 public int numberOfArithmeticSlices(int[] nums) {
  int ending=0,total=0;
  for(int i=2;i<nums.length;i++){
   if(nums[i]-nums[i-1]==nums[i-1]-nums[i-2])ending++;
   else ending=0;
   total+=ending;
  }
  return total;
 }
}
