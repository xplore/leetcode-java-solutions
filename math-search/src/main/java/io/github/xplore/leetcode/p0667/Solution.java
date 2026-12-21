package io.github.xplore.leetcode.p0667;

import java.util.*;
import java.math.*;

// Approach: build a zig-zag pattern with the numbers 1..k+1 (alternating low and high) giving k distinct differences, then append the rest in order.
// Time: O(n), Space: O(1).
public class Solution {
 public int[] constructArray(int length,int distinctCount) {
  int[] result=new int[length];int low=1,high=distinctCount+1,index=0;
  // Alternate between the smallest and largest unused numbers.
  while(low<=high){
   result[index]=((index&1)==0)?low++:high--;index++;
  }
  // The rest in ascending order add differences of 1.
  for(int value=distinctCount+2;value<=length;value++)result[index++]=value;
  return result;
 }
}
