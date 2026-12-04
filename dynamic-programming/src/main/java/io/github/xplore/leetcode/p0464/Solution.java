package io.github.xplore.leetcode.p0464;

import java.util.*;
import java.math.*;

public class Solution {
 public boolean canIWin(int maxChoosableInteger,int desiredTotal) {
  if(desiredTotal<=maxChoosableInteger)return true;
  int sum=maxChoosableInteger*(maxChoosableInteger+1)/2;
  if(sum<desiredTotal)return false;
  if(sum==desiredTotal)return (maxChoosableInteger&1)!=0;
  return win(0,desiredTotal,maxChoosableInteger,new byte[1<<maxChoosableInteger]);
 }
 private boolean win(int used,int remaining,int max,byte[] memo){
  if(memo[used]!=0)return memo[used]>0;
  for(int value=max;value>=1;value--){
   int bit=1<<(value-1);
   if((used&bit)==0 && (value>=remaining || !win(used|bit,remaining-value,max,memo))){
    memo[used]=1;return true;
   }
  }
  memo[used]=-1;return false;
 }
}
