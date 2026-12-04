package io.github.xplore.leetcode.p0523;

import java.util.*;
import java.math.*;

public class Solution {
 public boolean checkSubarraySum(int[] nums,int k) {
  Map<Integer,Integer> earliest=new HashMap<>();earliest.put(0,-1);
  int remainder=0;
  for(int i=0;i<nums.length;i++){
   remainder=(int)(((long)remainder+nums[i])%k);
   Integer previous=earliest.putIfAbsent(remainder,i);
   if(previous!=null && i-previous>=2)return true;
  }
  return false;
 }
}
