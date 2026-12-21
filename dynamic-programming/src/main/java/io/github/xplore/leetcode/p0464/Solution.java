package io.github.xplore.leetcode.p0464;

import java.util.*;
import java.math.*;

// Approach: bitmask DP with memoisation; the mask of used numbers fully describes the state (the remaining total is implied).
// A player wins if some unused number reaches the total or leaves the opponent in a losing state.
// Time: O(2^n * n), Space: O(2^n).
public class Solution {
 public boolean canIWin(int maxChoosableInteger,int desiredTotal) {
  // Trivial win: pick the largest number.
  if(desiredTotal<=maxChoosableInteger)return true;
  int sum=maxChoosableInteger*(maxChoosableInteger+1)/2;
  // Even if all numbers are used the total cannot be reached.
  if(sum<desiredTotal)return false;
  // All numbers are needed: the first player wins iff the count is odd.
  if(sum==desiredTotal)return (maxChoosableInteger&1)!=0;
  return win(0,desiredTotal,maxChoosableInteger,new byte[1<<maxChoosableInteger]);
 }
 private boolean win(int used,int remaining,int max,byte[] memo){
  if(memo[used]!=0)return memo[used]>0;
  for(int value=max;value>=1;value--){
   int bit=1<<(value-1);
   // Win now, or move to a state where the opponent loses.
   if((used&bit)==0 && (value>=remaining || !win(used|bit,remaining-value,max,memo))){
    memo[used]=1;return true;
   }
  }
  memo[used]=-1;return false;
 }
}
