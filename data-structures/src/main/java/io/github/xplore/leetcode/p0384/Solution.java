package io.github.xplore.leetcode.p0384;

import java.util.*;
import java.math.*;

// Approach: Fisher-Yates shuffle on a copy of the original array.
// Time: O(n), Space: O(n).
public class Solution {
 private final int[] original;
 private final java.util.Random random=new java.util.Random();
 public Solution(int[] nums){original=nums.clone();}
 public int[] reset(){return original.clone();}
 public int[] shuffle(){
  int[] result=original.clone();
  for(int index=result.length-1;index>0;index--){
   // Swap the current element with a random one among the first index+1 elements.
   int innerIndex=random.nextInt(index+1),temp=result[index];
   result[index]=result[innerIndex];result[innerIndex]=temp;
  }
  return result;
 }
}
