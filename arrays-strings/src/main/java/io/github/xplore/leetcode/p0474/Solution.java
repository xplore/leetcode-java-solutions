package io.github.xplore.leetcode.p0474;

import java.util.*;
import java.math.*;

public class Solution {
 public int findMaxForm(String[] strs,int m,int n) {
  int width=n+1;short[] dp=new short[(m+1)*width];
  for(String s:strs){
   int zeros=0;
   for(int i=0;i<s.length();i++)if(s.charAt(i)=='0')zeros++;
   int ones=s.length()-zeros;
   if(zeros>m || ones>n)continue;
   for(int z=m;z>=zeros;z--)
    for(int o=n;o>=ones;o--){
     int index=z*width+o;
     dp[index]=(short)Math.max(dp[index],1+dp[(z-zeros)*width+o-ones]);
    }
  }
  return dp[m*width+n];
 }
}
