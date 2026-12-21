package io.github.xplore.leetcode.p0526;

import java.util.*;
import java.math.*;

// Approach: bitmask DP. allowed[p] = set of numbers that can go into position p; positions are filled in order of the count of used numbers.
// Time: O(2^n * n), Space: O(2^n).
public class Solution {
 public int countArrangement(int size) {
  // allowed[position] as a bitmask of values that satisfy the divisibility rule.
  int[] allowed=new int[size+1];
  for(int position=1;position<=size;position++)
   for(int value=1;value<=size;value++)
    if(position%value==0 || value%position==0)allowed[position]|=1<<(value-1);
  int[] memo=new int[1<<size];Arrays.fill(memo,-1);memo[0]=1;
  return count((1<<size)-1,allowed,memo);
 }
 private int count(int available,int[] allowed,int[] memo){
  if(memo[available]>=0)return memo[available];
  // Choose among the unused values allowed in the next position.
  int choices=available&allowed[Integer.bitCount(available)],total=0;
  while(choices!=0){
   int bit=choices&-choices;choices-=bit;
   total+=count(available^bit,allowed,memo);
  }
  return memo[available]=total;
 }
}
