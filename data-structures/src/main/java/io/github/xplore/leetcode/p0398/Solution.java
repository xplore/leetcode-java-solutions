package io.github.xplore.leetcode.p0398;

import java.util.*;
import java.math.*;

public class Solution {
 private final int[] nums;
 private final java.util.Random random=new java.util.Random();
 public Solution(int[] nums){this.nums=nums;}
 public int pick(int target){
  int selected=-1,count=0;
  for(int i=0;i<nums.length;i++)
   if(nums[i]==target && random.nextInt(++count)==0)selected=i;
  return selected;
 }
}
