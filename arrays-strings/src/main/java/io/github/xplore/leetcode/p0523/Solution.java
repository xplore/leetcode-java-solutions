package io.github.xplore.leetcode.p0523;

import java.util.*;
import java.math.*;

// Approach: prefix sums modulo k; two equal remainders at indices at least 2 apart mean a subarray sum divisible by k.
// Time: O(n), Space: O(min(n, k)).
public class Solution {
 public boolean checkSubarraySum(int[] nums,int divisor) {
  // earliest[r] = first index where the prefix remainder was r (empty prefix at index -1).
  Map<Integer,Integer> earliest=new HashMap<>();earliest.put(0,-1);
  int remainder=0;
  for(int numIndex=0;numIndex<nums.length;numIndex++){
   remainder=(int)(((long)remainder+nums[numIndex])%divisor);
   Integer previous=earliest.putIfAbsent(remainder,numIndex);
   // Same remainder seen before with at least two elements between.
   if(previous!=null && numIndex-previous>=2)return true;
  }
  return false;
 }
}
