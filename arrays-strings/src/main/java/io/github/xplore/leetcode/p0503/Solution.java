package io.github.xplore.leetcode.p0503;

import java.util.*;
import java.math.*;

public class Solution {
 public int[] nextGreaterElements(int[] nums) {
  int n=nums.length,top=0;
  int[] result=new int[n],stack=new int[n];
  Arrays.fill(result,-1);
  for(int i=0;i<2*n;i++){
   int index=i%n;
   while(top>0 && nums[stack[top-1]]<nums[index])result[stack[--top]]=nums[index];
   if(i<n)stack[top++]=i;
  }
  return result;
 }
}
