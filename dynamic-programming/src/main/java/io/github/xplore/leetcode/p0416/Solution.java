package io.github.xplore.leetcode.p0416;

import java.util.*;
import java.math.*;

// Approach: subset-sum with a bitset stored in a long array; shift-or for each number. Target is half the total sum.
// Time: O(n * sum / 64), Space: O(sum / 64).
public class Solution {
 public boolean canPartition(int[] nums) {
  int sum=0;for(int num:nums)sum+=num;
  // Odd total can never split evenly.
  if((sum&1)!=0)return false;
  int target=sum/2;
  long[] reachable=new long[(target>>>6)+1];reachable[0]=1;
  for(int num:nums){
   if(num>target)return false;
   // Shift the bitset left by 'num' bits (word shift + bit shift).
   int words=num>>>6,bits=num&63;
   for(int innerIndex=reachable.length-1;innerIndex>=words;innerIndex--){
    long shifted=reachable[innerIndex-words]<<bits;
    if(bits!=0 && innerIndex>words)shifted|=reachable[innerIndex-words-1]>>>(64-bits);
    reachable[innerIndex]|=shifted;
   }
   // Early exit once the target sum is reachable.
   if((reachable[target>>>6]&(1L<<(target&63)))!=0)return true;
  }
  return false;
 }
}
