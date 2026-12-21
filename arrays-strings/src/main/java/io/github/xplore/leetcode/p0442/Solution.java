package io.github.xplore.leetcode.p0442;

import java.util.*;
import java.math.*;

// Approach: use the sign of nums[value-1] as a 'seen' mark; a value finding a negative marker is a duplicate.
// The array is restored afterwards.
// Time: O(n), Space: O(1).
public class Solution {
 public List<Integer> findDuplicates(int[] nums) {
  List<Integer> result=new ArrayList<>();
  for(int numIndex=0;numIndex<nums.length;numIndex++){
   int value=Math.abs(nums[numIndex]),index=value-1;
   // Already marked: second occurrence.
   if(nums[index]<0)result.add(value);
   else nums[index]=-nums[index];
  }
  // Restore the original values.
  for(int numIndex=0;numIndex<nums.length;numIndex++)nums[numIndex]=Math.abs(nums[numIndex]);
  return result;
 }
}
