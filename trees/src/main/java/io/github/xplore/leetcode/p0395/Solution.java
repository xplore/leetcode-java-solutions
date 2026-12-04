package io.github.xplore.leetcode.p0395;

import java.util.*;
import java.math.*;

public class Solution {
 public int longestSubstring(String s,int k) {
  if(k<=1)return s.length();
  int[] counts=new int[26];
  for(int i=0;i<s.length();i++)counts[s.charAt(i)-'a']++;
  int limit=0;for(int count:counts)if(count>=k)limit++;
  int best=0;
  for(int target=1;target<=limit;target++){
   Arrays.fill(counts,0);
   int left=0,unique=0,qualified=0;
   for(int right=0;right<s.length();right++){
    int c=s.charAt(right)-'a';
    if(counts[c]++==0)unique++;
    if(counts[c]==k)qualified++;
    while(unique>target){
     c=s.charAt(left++)-'a';
     if(counts[c]==k)qualified--;
     if(--counts[c]==0)unique--;
    }
    if(unique==qualified)best=Math.max(best,right-left+1);
   }
  }
  return best;
 }
}
