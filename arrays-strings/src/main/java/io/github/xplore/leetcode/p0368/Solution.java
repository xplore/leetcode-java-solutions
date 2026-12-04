package io.github.xplore.leetcode.p0368;

import java.util.*;
import java.math.*;

public class Solution {
 public List<Integer> largestDivisibleSubset(int[] nums) {
  Arrays.sort(nums);
  int n=nums.length,best=0;
  int[] length=new int[n];
  for(int i=0;i<n;i++){
   length[i]=1;
   for(int j=i-1;j>=0;j--)
    if(length[j]>=length[i] && nums[i]%nums[j]==0)length[i]=length[j]+1;
   if(length[i]>length[best])best=i;
  }
  List<Integer> result=new ArrayList<>(length[best]);
  int remaining=length[best],last=nums[best];
  for(int i=best;i>=0 && remaining>0;i--)
   if(length[i]==remaining && last%nums[i]==0){
    result.add(nums[i]);last=nums[i];remaining--;
   }
  return result;
 }
}
