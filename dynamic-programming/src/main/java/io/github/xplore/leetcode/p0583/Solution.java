package io.github.xplore.leetcode.p0583;

import java.util.*;
import java.math.*;

// Approach: answer = len1 + len2 - 2 * LCS, using a rolling 1-D LCS DP.
// Time: O(m*n), Space: O(min(m, n)).
public class Solution {
 public int minDistance(String word1,String word2) {
  // Make word2 the shorter word.
  if(word1.length()<word2.length()){String temp=word1;word1=word2;word2=temp;}
  int word2Length=word2.length();short[] memo=new short[word2Length+1];
  for(int charIndex=0;charIndex<word1.length();charIndex++){
   int diagonal=0;
   for(int word2Index=1;word2Index<=word2Length;word2Index++){
    int previous=memo[word2Index];
    // LCS: matching characters extend the diagonal value.
    memo[word2Index]=(short)(word1.charAt(charIndex)==word2.charAt(word2Index-1)?diagonal+1:Math.max(memo[word2Index],memo[word2Index-1]));
    diagonal=previous;
   }
  }
  return word1.length()+word2Length-2*memo[word2Length];
 }
}
