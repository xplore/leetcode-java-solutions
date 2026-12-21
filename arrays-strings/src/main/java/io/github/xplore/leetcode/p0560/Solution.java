package io.github.xplore.leetcode.p0560;

import java.util.*;
import java.math.*;

// Approach: prefix sums with a frequency map; the number of subarrays ending here with sum k equals the count of earlier prefixes equal to prefix - k.
// Time: O(n), Space: O(n).
public class Solution {
 public int subarraySum(int[] nums,int target) {
  Map<Integer,Integer> counts=new HashMap<>();counts.put(0,1);
  int prefix=0,total=0;
  for(int value:nums){
   prefix+=value;total+=counts.getOrDefault(prefix-target,0);
   counts.put(prefix,counts.getOrDefault(prefix,0)+1);
  }
  return total;
 }
}
