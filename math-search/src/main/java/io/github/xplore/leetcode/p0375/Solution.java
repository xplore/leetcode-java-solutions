package io.github.xplore.leetcode.p0375;

import java.util.*;
import java.math.*;

public class Solution {
 public int getMoneyAmount(int n) {
  int[][] dp=new int[n+2][n+2];
  for(int lo=n-1;lo>=1;lo--){
   for(int hi=lo+1;hi<=n;hi++){
    int best=Integer.MAX_VALUE;
    for(int guess=lo;guess<hi && guess<best;guess++)
     best=Math.min(best,guess+Math.max(dp[lo][guess-1],dp[guess+1][hi]));
    dp[lo][hi]=best;
   }
  }
  return dp[1][n];
 }
}
