package io.github.xplore.leetcode.p0565;

import java.util.*;
import java.math.*;

public class Solution {
 public int arrayNesting(int[] nums) {
  int best=0;
  for(int start=0;start<nums.length;start++){
   int current=start,length=0;
   while(nums[current]>=0){
    int next=nums[current];nums[current]=~next;current=next;length++;
   }
   best=Math.max(best,length);
  }
  for(int i=0;i<nums.length;i++)nums[i]=~nums[i];
  return best;
 }
}
