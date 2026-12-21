package io.github.xplore.leetcode.p0375;

import java.util.*;
import java.math.*;

// Approach: interval DP. memo[low][high] = minimum money needed to guarantee a win for numbers low..high;
// choose the guess that minimises the worst-case cost (the guess plus the more expensive side).
// Time: O(n^3), Space: O(n^2).
public class Solution {
 public int getMoneyAmount(int maxNumber) {
  int[][] memo=new int[maxNumber+2][maxNumber+2];
  // Build intervals from small to large.
  for(int low=maxNumber-1;low>=1;low--){
   for(int high=low+1;high<=maxNumber;high++){
    int best=Integer.MAX_VALUE;
    // Pruning: a guess can never cost more than the best found so far.
    for(int guess=low;guess<high && guess<best;guess++)
     best=Math.min(best,guess+Math.max(memo[low][guess-1],memo[guess+1][high]));
    memo[low][high]=best;
   }
  }
  return memo[1][maxNumber];
 }
}
