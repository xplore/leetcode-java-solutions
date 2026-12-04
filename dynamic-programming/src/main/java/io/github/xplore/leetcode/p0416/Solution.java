package io.github.xplore.leetcode.p0416;

import java.util.*;
import java.math.*;

public class Solution {
 public boolean canPartition(int[] nums) {
  int sum=0;for(int x:nums)sum+=x;
  if((sum&1)!=0)return false;
  int target=sum/2;
  long[] reachable=new long[(target>>>6)+1];reachable[0]=1;
  for(int x:nums){
   if(x>target)return false;
   int words=x>>>6,bits=x&63;
   for(int j=reachable.length-1;j>=words;j--){
    long shifted=reachable[j-words]<<bits;
    if(bits!=0 && j>words)shifted|=reachable[j-words-1]>>>(64-bits);
    reachable[j]|=shifted;
   }
   if((reachable[target>>>6]&(1L<<(target&63)))!=0)return true;
  }
  return false;
 }
}
