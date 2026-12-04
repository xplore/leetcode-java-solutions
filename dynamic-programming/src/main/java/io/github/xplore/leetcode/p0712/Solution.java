package io.github.xplore.leetcode.p0712;

import java.util.*;
import java.math.*;

public class Solution {
 public int minimumDeleteSum(String s1,String s2) {
  if(s1.length()<s2.length()){String temp=s1;s1=s2;s2=temp;}
  int n=s2.length();int[] dp=new int[n+1];
  for(int j=1;j<=n;j++)dp[j]=dp[j-1]+s2.charAt(j-1);
  for(int i=0;i<s1.length();i++){
   int diagonal=dp[0];dp[0]+=s1.charAt(i);
   for(int j=1;j<=n;j++){
    int previous=dp[j];
    dp[j]=s1.charAt(i)==s2.charAt(j-1)?diagonal:
     Math.min(dp[j]+s1.charAt(i),dp[j-1]+s2.charAt(j-1));
    diagonal=previous;
   }
  }
  return dp[n];
 }
}
