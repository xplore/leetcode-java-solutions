package io.github.xplore.leetcode.p0454;

import java.util.*;
import java.math.*;

// Approach: meet in the middle; count all sums from the first two arrays, then look up the negated sums of the other two.
// Time: O(n^2), Space: O(n^2).
public class Solution {
 public int fourSumCount(int[] nums1,int[] nums2,int[] nums3,int[] nums4) {
  Map<Integer,Integer> counts=new HashMap<>();
  // All pair sums of nums1 and nums2 with their counts.
  for(int first:nums1)for(int second:nums2)counts.merge(first+second,1,Integer::sum);
  int result=0;
  // For each pair from nums3 and nums4, find a matching negative sum.
  for(int count:nums3)for(int distance:nums4)result+=counts.getOrDefault(-count-distance,0);
  return result;
 }
}
