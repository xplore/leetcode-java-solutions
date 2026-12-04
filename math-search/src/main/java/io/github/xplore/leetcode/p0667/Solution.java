package io.github.xplore.leetcode.p0667;

import java.util.*;
import java.math.*;

public class Solution {
 public int[] constructArray(int n,int k) {
  int[] result=new int[n];int low=1,high=k+1,index=0;
  while(low<=high){
   result[index]=((index&1)==0)?low++:high--;index++;
  }
  for(int value=k+2;value<=n;value++)result[index++]=value;
  return result;
 }
}
