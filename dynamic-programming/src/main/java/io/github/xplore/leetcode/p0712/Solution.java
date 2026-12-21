package io.github.xplore.leetcode.p0712;

import java.util.*;
import java.math.*;

// Approach: DP like LCS but minimising the deleted ASCII sum; rolling 1-D array.
// Time: O(m*n), Space: O(min(m, n)).
public class Solution {
 public int minimumDeleteSum(String firstText,String secondText) {
  // Make the second string the shorter one.
  if(firstText.length()<secondText.length()){String temp=firstText;firstText=secondText;secondText=temp;}
  int s2Length=secondText.length();int[] memo=new int[s2Length+1];
  // Row 0: delete every character of the second string.
  for(int s2Index=1;s2Index<=s2Length;s2Index++)memo[s2Index]=memo[s2Index-1]+secondText.charAt(s2Index-1);
  for(int charIndex=0;charIndex<firstText.length();charIndex++){
   int diagonal=memo[0];memo[0]+=firstText.charAt(charIndex);
   for(int s2Index=1;s2Index<=s2Length;s2Index++){
    int previous=memo[s2Index];
    // Equal characters are kept; otherwise delete one of them.
    memo[s2Index]=firstText.charAt(charIndex)==secondText.charAt(s2Index-1)?diagonal:
     Math.min(memo[s2Index]+firstText.charAt(charIndex),memo[s2Index-1]+secondText.charAt(s2Index-1));
    diagonal=previous;
   }
  }
  return memo[s2Length];
 }
}
