package io.github.xplore.leetcode.p0718;

import java.util.*;
import java.math.*;

public class Solution {
 public int findLength(int[] nums1,int[] nums2) {
  int best=0,n=nums1.length,m=nums2.length;
  for(int offset=1-m;offset<n;offset++){
   int i=Math.max(0,offset),j=Math.max(0,-offset),overlap=Math.min(n-i,m-j);
   if(overlap<=best)continue;
   int run=0;
   for(int k=0;k<overlap;k++){
    run=nums1[i+k]==nums2[j+k]?run+1:0;
    best=Math.max(best,run);
   }
  }
  return best;
 }
}
