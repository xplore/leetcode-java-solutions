package io.github.xplore.leetcode.p0503;

import java.util.*;
import java.math.*;

// Approach: monotonic stack over the array scanned twice (circular); indices are pushed during the first pass only.
// Time: O(n), Space: O(n).
public class Solution {
 public int[] nextGreaterElements(int[] nums) {
  int numsLength=nums.length,top=0;
  int[] result=new int[numsLength],stack=new int[numsLength];
  Arrays.fill(result,-1);
  for(int otherIndex=0;otherIndex<2*numsLength;otherIndex++){
   int index=otherIndex%numsLength;
   // Current value is the next greater element for smaller values on the stack.
   while(top>0 && nums[stack[top-1]]<nums[index])result[stack[--top]]=nums[index];
   if(otherIndex<numsLength)stack[top++]=otherIndex;
  }
  return result;
 }
}
