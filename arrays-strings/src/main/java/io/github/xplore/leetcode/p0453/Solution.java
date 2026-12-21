package io.github.xplore.leetcode.p0453;

import java.util.*;
import java.math.*;

// Approach: moving n-1 elements up is equivalent to lowering one; the answer is the sum of all differences from the minimum.
// Time: O(n), Space: O(1).
public class Solution {
 public int minMoves(int[] nums) {
  int min=nums[0];long sum=0;
  for(int value:nums){min=Math.min(min,value);sum+=value;}
  return (int)(sum-(long)min*nums.length);
 }
}
