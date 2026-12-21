package io.github.xplore.leetcode.p0553;

import java.util.*;
import java.math.*;

// Approach: math. To maximise a/b/c/..., divide by the smallest possible value: a / (b / c / d ...), i.e. wrap everything after the first divisor in parentheses.
// Time: O(n), Space: O(1).
public class Solution {
 public String optimalDivision(int[] nums) {
  StringBuilder result=new StringBuilder().append(nums[0]);
  if(nums.length==1)return result.toString();
  result.append('/');
  if(nums.length>2)result.append('(');
  result.append(nums[1]);
  for(int numIndex=2;numIndex<nums.length;numIndex++)result.append('/').append(nums[numIndex]);
  if(nums.length>2)result.append(')');
  return result.toString();
 }
}
