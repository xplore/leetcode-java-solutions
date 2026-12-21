package io.github.xplore.leetcode.p0474;

import java.util.*;
import java.math.*;

// Approach: 0/1 knapsack with two capacities (zeros, ones); memo[z][o] = max strings using at most z zeros and o ones.
// Time: O(len * m * n), Space: O(m * n).
public class Solution {
 public int findMaxForm(String[] strs,int zeroLimit,int oneLimit) {
  int width=oneLimit+1;short[] memo=new short[(zeroLimit+1)*width];
  for(String str:strs){
   // Count zeros and ones in this string.
   int zeros=0;
   for(int charIndex=0;charIndex<str.length();charIndex++)if(str.charAt(charIndex)=='0')zeros++;
   int ones=str.length()-zeros;
   if(zeros>zeroLimit || ones>oneLimit)continue;
   // Iterate capacities downwards so each string is used at most once.
   for(int zeroCount=zeroLimit;zeroCount>=zeros;zeroCount--)
    for(int other=oneLimit;other>=ones;other--){
     int index=zeroCount*width+other;
     memo[index]=(short)Math.max(memo[index],1+memo[(zeroCount-zeros)*width+other-ones]);
    }
  }
  return memo[zeroLimit*width+oneLimit];
 }
}
