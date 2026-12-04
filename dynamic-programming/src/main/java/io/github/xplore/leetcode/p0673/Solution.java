package io.github.xplore.leetcode.p0673;

import java.util.*;
import java.math.*;

public class Solution {
 public int findNumberOfLIS(int[] nums) {
  int[] sorted=nums.clone();Arrays.sort(sorted);
  int unique=0;
  for(int value:sorted)if(unique==0 || sorted[unique-1]!=value)sorted[unique++]=value;
  int[] lengths=new int[unique+1],counts=new int[unique+1];
  for(int value:nums){
   int lo=0,hi=unique;
   while(lo<hi){int mid=(lo+hi)>>>1;if(sorted[mid]<value)lo=mid+1;else hi=mid;}
   int rank=lo+1,best=0,ways=0;
   for(int i=rank-1;i>0;i-=i&-i){
    if(lengths[i]>best){best=lengths[i];ways=counts[i];}
    else if(lengths[i]==best)ways+=counts[i];
   }
   if(best==0)ways=1;
   for(int i=rank;i<=unique;i+=i&-i){
    if(best+1>lengths[i]){lengths[i]=best+1;counts[i]=ways;}
    else if(best+1==lengths[i])counts[i]+=ways;
   }
  }
  int best=0,ways=0;
  for(int i=unique;i>0;i-=i&-i){
   if(lengths[i]>best){best=lengths[i];ways=counts[i];}
   else if(lengths[i]==best)ways+=counts[i];
  }
  return ways;
 }
}
