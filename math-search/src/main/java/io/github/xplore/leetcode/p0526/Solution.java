package io.github.xplore.leetcode.p0526;

import java.util.*;
import java.math.*;

public class Solution {
 public int countArrangement(int n) {
  int[] allowed=new int[n+1];
  for(int position=1;position<=n;position++)
   for(int value=1;value<=n;value++)
    if(position%value==0 || value%position==0)allowed[position]|=1<<(value-1);
  int[] memo=new int[1<<n];Arrays.fill(memo,-1);memo[0]=1;
  return count((1<<n)-1,allowed,memo);
 }
 private int count(int available,int[] allowed,int[] memo){
  if(memo[available]>=0)return memo[available];
  int choices=available&allowed[Integer.bitCount(available)],total=0;
  while(choices!=0){
   int bit=choices&-choices;choices-=bit;
   total+=count(available^bit,allowed,memo);
  }
  return memo[available]=total;
 }
}
