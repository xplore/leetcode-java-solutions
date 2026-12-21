package io.github.xplore.leetcode.p0395;

import java.util.*;
import java.math.*;

// Approach: for each allowed number of distinct letters (1..maxUnique) run a sliding window.
// A window is valid when every letter in it appears at least k times (unique == qualified).
// Time: O(26 * n), Space: O(1).
public class Solution {
 public int longestSubstring(String text,int minRepeat) {
  // Every substring qualifies when k <= 1.
  if(minRepeat<=1)return text.length();
  int[] counts=new int[26];
  for(int charIndex=0;charIndex<text.length();charIndex++)counts[text.charAt(charIndex)-'a']++;
  // maxUnique = number of distinct letters that can reach k occurrences.
  int maxUnique=0;for(int count:counts)if(count>=minRepeat)maxUnique++;
  int best=0;
  // Fix the number of distinct letters allowed in the window.
  for(int target=1;target<=maxUnique;target++){
   Arrays.fill(counts,0);
   int left=0,unique=0,qualified=0;
   for(int right=0;right<text.length();right++){
    int count=text.charAt(right)-'a';
    // unique = distinct letters in the window; qualified = letters with at least k occurrences.
    if(counts[count]++==0)unique++;
    if(counts[count]==minRepeat)qualified++;
    // Too many distinct letters: shrink from the left.
    while(unique>target){
     count=text.charAt(left++)-'a';
     if(counts[count]==minRepeat)qualified--;
     if(--counts[count]==0)unique--;
    }
    // Window where all letters meet the threshold.
    if(unique==qualified)best=Math.max(best,right-left+1);
   }
  }
  return best;
 }
}
