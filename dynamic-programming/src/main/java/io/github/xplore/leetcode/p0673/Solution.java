package io.github.xplore.leetcode.p0673;

import java.util.*;
import java.math.*;

// Approach: Fenwick tree over compressed values storing (best length, count of ways); process the array in order.
// Time: O(n log n), Space: O(n).
public class Solution {
 public int findNumberOfLIS(int[] nums) {
  // Compress values.
  int[] sorted=nums.clone();Arrays.sort(sorted);
  int unique=0;
  for(int value:sorted)if(unique==0 || sorted[unique-1]!=value)sorted[unique++]=value;
  int[] lengths=new int[unique+1],counts=new int[unique+1];
  for(int value:nums){
   int low=0,high=unique;
   while(low<high){int mid=(low+high)>>>1;if(sorted[mid]<value)low=mid+1;else high=mid;}
   int rank=low+1,best=0,ways=0;
   // Query: best length and number of ways among smaller values.
   for(int index=rank-1;index>0;index-=index&-index){
    if(lengths[index]>best){best=lengths[index];ways=counts[index];}
    else if(lengths[index]==best)ways+=counts[index];
   }
   if(best==0)ways=1;
   // Update: this value extends the best length by one.
   for(int index=rank;index<=unique;index+=index&-index){
    if(best+1>lengths[index]){lengths[index]=best+1;counts[index]=ways;}
    else if(best+1==lengths[index])counts[index]+=ways;
   }
  }
  int best=0,ways=0;
  for(int index=unique;index>0;index-=index&-index){
   if(lengths[index]>best){best=lengths[index];ways=counts[index];}
   else if(lengths[index]==best)ways+=counts[index];
  }
  return ways;
 }
}
