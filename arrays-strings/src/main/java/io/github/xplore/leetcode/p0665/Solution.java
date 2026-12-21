package io.github.xplore.leetcode.p0665;

import java.util.*;
import java.math.*;

// Approach: single pass allowing one fix; when a drop is found, lower the previous value if possible, otherwise raise the current one.
// Time: O(n), Space: O(1).
public class Solution {
 public boolean checkPossibility(int[] nums) {
  int previous=nums[0];boolean changed=false;
  for(int numIndex=1;numIndex<nums.length;numIndex++){
   // In order: nothing to fix.
   if(nums[numIndex]>=previous){previous=nums[numIndex];continue;}
   // Second violation: impossible.
   if(changed)return false;
   changed=true;
   // Fix by lowering the previous element (if it can) - otherwise the current element is raised to the previous.
   if(numIndex==1 || nums[numIndex]>=nums[numIndex-2])previous=nums[numIndex];
  }
  return true;
 }
}
