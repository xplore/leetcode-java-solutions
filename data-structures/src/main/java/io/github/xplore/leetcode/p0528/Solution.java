package io.github.xplore.leetcode.p0528;

import java.util.*;
import java.math.*;

// Approach: prefix sums of the weights and binary search; a random number in [1, total] falls in exactly one weight's range.
// Time: O(log n) per pick, Space: O(n).
public class Solution {
 private final int[] prefix;
 private final java.util.Random random=new java.util.Random();
 public Solution(int[] values){
  prefix=values.clone();
  for(int prefixIndex=1;prefixIndex<prefix.length;prefixIndex++)prefix[prefixIndex]+=prefix[prefixIndex-1];
 }
 public int pickIndex(){
  // Random target in [1, total]; find the first prefix >= target.
  int target=random.nextInt(prefix[prefix.length-1])+1,low=0,high=prefix.length-1;
  while(low<high){
   int mid=(low+high)>>>1;
   if(prefix[mid]<target)low=mid+1;else high=mid;
  }
  return low;
 }
}
