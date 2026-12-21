package io.github.xplore.leetcode.p0467;

import java.util.*;
import java.math.*;

// Approach: for every ending letter keep the longest wraparound substring ending with it; the answer is the sum of those lengths.
// A run counts as long as consecutive letters follow the alphabet cyclically.
// Time: O(n), Space: O(1).
public class Solution {
 public int findSubstringInWraproundString(String text) {
  int[] longest=new int[26];int run=0,total=0;
  for(int charIndex=0;charIndex<text.length();charIndex++){
   // Consecutive letters in alphabet order (with z -> a wrap) extend the run.
   if(charIndex>0 && (text.charAt(charIndex)-text.charAt(charIndex-1)+26)%26==1)run++;
   else run=1;
   int letter=text.charAt(charIndex)-'a';
   // Only the extra length beyond the previous best adds new distinct substrings.
   if(run>longest[letter]){total+=run-longest[letter];longest[letter]=run;}
  }
  return total;
 }
}
