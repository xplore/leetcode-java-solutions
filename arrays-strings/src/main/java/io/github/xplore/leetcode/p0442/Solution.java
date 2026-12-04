package io.github.xplore.leetcode.p0442;

import java.util.*;
import java.math.*;

public class Solution {
 public List<Integer> findDuplicates(int[] nums) {
  List<Integer> result=new ArrayList<>();
  for(int i=0;i<nums.length;i++){
   int value=Math.abs(nums[i]),index=value-1;
   if(nums[index]<0)result.add(value);
   else nums[index]=-nums[index];
  }
  for(int i=0;i<nums.length;i++)nums[i]=Math.abs(nums[i]);
  return result;
 }
}
