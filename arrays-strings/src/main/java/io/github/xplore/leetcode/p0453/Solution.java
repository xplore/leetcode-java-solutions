package io.github.xplore.leetcode.p0453;

import java.util.*;
import java.math.*;

public class Solution {
 public int minMoves(int[] nums) {
  int min=nums[0];long sum=0;
  for(int value:nums){min=Math.min(min,value);sum+=value;}
  return (int)(sum-(long)min*nums.length);
 }
}
