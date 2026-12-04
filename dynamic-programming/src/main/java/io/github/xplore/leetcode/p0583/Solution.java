package io.github.xplore.leetcode.p0583;

import java.util.*;
import java.math.*;

public class Solution {
 public int minDistance(String word1,String word2) {
  if(word1.length()<word2.length()){String temp=word1;word1=word2;word2=temp;}
  int n=word2.length();short[] dp=new short[n+1];
  for(int i=0;i<word1.length();i++){
   int diagonal=0;
   for(int j=1;j<=n;j++){
    int previous=dp[j];
    dp[j]=(short)(word1.charAt(i)==word2.charAt(j-1)?diagonal+1:Math.max(dp[j],dp[j-1]));
    diagonal=previous;
   }
  }
  return word1.length()+n-2*dp[n];
 }
}
