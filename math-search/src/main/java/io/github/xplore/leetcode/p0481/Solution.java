package io.github.xplore.leetcode.p0481;

import java.util.*;
import java.math.*;

public class Solution {
 public int magicalString(int n) {
  if(n<=3)return 1;
  int[] twos=new int[(n+31)>>>5];twos[0]=6;
  int read=2,write=3,value=1,ones=1;
  while(write<n){
   int count=1+((twos[read>>>5]>>>(read&31))&1);read++;
   for(int j=0;j<count && write<n;j++,write++){
    if(value==1)ones++;
    else twos[write>>>5]|=1<<(write&31);
   }
   value=3-value;
  }
  return ones;
 }
}
