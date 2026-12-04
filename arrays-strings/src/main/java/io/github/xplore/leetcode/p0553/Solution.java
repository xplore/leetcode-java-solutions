package io.github.xplore.leetcode.p0553;

import java.util.*;
import java.math.*;

public class Solution {
 public String optimalDivision(int[] nums) {
  StringBuilder result=new StringBuilder().append(nums[0]);
  if(nums.length==1)return result.toString();
  result.append('/');
  if(nums.length>2)result.append('(');
  result.append(nums[1]);
  for(int i=2;i<nums.length;i++)result.append('/').append(nums[i]);
  if(nums.length>2)result.append(')');
  return result.toString();
 }
}
