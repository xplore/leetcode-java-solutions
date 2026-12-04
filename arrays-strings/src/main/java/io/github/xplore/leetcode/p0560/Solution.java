package io.github.xplore.leetcode.p0560;

import java.util.*;
import java.math.*;

public class Solution {
 public int subarraySum(int[] nums,int k) {
  Map<Integer,Integer> counts=new HashMap<>();counts.put(0,1);
  int prefix=0,total=0;
  for(int value:nums){
   prefix+=value;total+=counts.getOrDefault(prefix-k,0);
   counts.put(prefix,counts.getOrDefault(prefix,0)+1);
  }
  return total;
 }
}
