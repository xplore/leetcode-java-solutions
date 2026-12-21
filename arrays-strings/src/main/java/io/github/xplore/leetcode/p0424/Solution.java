package io.github.xplore.leetcode.p0424;

import java.util.*;
import java.math.*;

// Approach: sliding window that never shrinks; window size - most frequent letter count must be <= k.
// Time: O(n), Space: O(1).
public class Solution {
 public int characterReplacement(String text,int maxReplacements) {
  int[] counts=new int[26];int left=0,maxFrequency=0;
  for(int right=0;right<text.length();right++){
   maxFrequency=Math.max(maxFrequency,++counts[text.charAt(right)-'A']);
   // Too many replacements needed: slide the window by moving left once.
   if(right-left+1-maxFrequency>maxReplacements)counts[text.charAt(left++)-'A']--;
  }
  return text.length()-left;
 }
}
