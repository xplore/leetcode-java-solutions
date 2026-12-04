package io.github.xplore.leetcode.p0516;

import java.util.*;
import java.math.*;

public class Solution {
 public int longestPalindromeSubseq(String s) {
  int n=s.length();short[] dp=new short[n];
  for(int left=n-1;left>=0;left--){
   int diagonal=0;dp[left]=1;
   for(int right=left+1;right<n;right++){
    int previous=dp[right];
    dp[right]=(short)(s.charAt(left)==s.charAt(right)?diagonal+2:Math.max(dp[right],dp[right-1]));
    diagonal=previous;
   }
  }
  return dp[n-1];
 }
}
