package io.github.xplore.leetcode.p0384;

import java.util.*;
import java.math.*;

public class Solution {
 private final int[] original;
 private final java.util.Random random=new java.util.Random();
 public Solution(int[] nums){original=nums.clone();}
 public int[] reset(){return original.clone();}
 public int[] shuffle(){
  int[] result=original.clone();
  for(int i=result.length-1;i>0;i--){
   int j=random.nextInt(i+1),temp=result[i];
   result[i]=result[j];result[j]=temp;
  }
  return result;
 }
}
