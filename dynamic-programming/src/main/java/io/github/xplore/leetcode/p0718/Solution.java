package io.github.xplore.leetcode.p0718;

import java.util.*;
import java.math.*;

// Approach: slide one array over the other (every relative offset) and track the longest run of equal elements.
// Time: O(m*n), Space: O(1).
public class Solution {
 public int findLength(int[] nums1,int[] nums2) {
  int best=0,nums1Length=nums1.length,nums2Length=nums2.length;
  for(int offset=1-nums2Length;offset<nums1Length;offset++){
   // Overlap region of the two arrays at this offset.
   int index=Math.max(0,offset),innerIndex=Math.max(0,-offset),overlap=Math.min(nums1Length-index,nums2Length-innerIndex);
   // Cannot beat the best answer.
   if(overlap<=best)continue;
   int run=0;
   for(int thirdIndex=0;thirdIndex<overlap;thirdIndex++){
    // Longest common run in the overlap.
    run=nums1[index+thirdIndex]==nums2[innerIndex+thirdIndex]?run+1:0;
    best=Math.max(best,run);
   }
  }
  return best;
 }
}
