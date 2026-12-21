package io.github.xplore.leetcode.p0516;

import java.util.*;
import java.math.*;

// Approach: interval DP in a 1-D array: if the end characters match, add 2 to the inner result; otherwise take the better of dropping one end.
// Time: O(n^2), Space: O(n).
public class Solution {
 public int longestPalindromeSubseq(String text) {
  int textLength=text.length();short[] memo=new short[textLength];
  for(int left=textLength-1;left>=0;left--){
   int diagonal=0;memo[left]=1;
   for(int right=left+1;right<textLength;right++){
    int previous=memo[right];
    // Matching ends extend the inner palindrome by 2; otherwise skip one end.
    memo[right]=(short)(text.charAt(left)==text.charAt(right)?diagonal+2:Math.max(memo[right],memo[right-1]));
    diagonal=previous;
   }
  }
  return memo[textLength-1];
 }
}
