package io.github.xplore.leetcode.p0456;

import java.util.*;
import java.math.*;

public class Solution {
 public boolean find132pattern(int[] nums) {
  int top=nums.length,middle=Integer.MIN_VALUE;
  for(int i=nums.length-1;i>=0;i--){
   int value=nums[i];
   if(value<middle)return true;
   while(top<nums.length && value>nums[top])middle=nums[top++];
   nums[--top]=value;
  }
  return false;
 }
}
