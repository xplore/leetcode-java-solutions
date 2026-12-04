package io.github.xplore.leetcode.p0462;

import java.util.*;
import java.math.*;

public class Solution {
 public int minMoves2(int[] nums) {
  int lo=0,hi=nums.length-1,target=nums.length/2;
  java.util.Random random=new java.util.Random();
  while(lo<hi){
   int pivot=nums[lo+random.nextInt(hi-lo+1)],lt=lo,i=lo,gt=hi;
   while(i<=gt){
    if(nums[i]<pivot)swap(nums,i++,lt++);
    else if(nums[i]>pivot)swap(nums,i,gt--);
    else i++;
   }
   if(target<lt)hi=lt-1;
   else if(target>gt)lo=gt+1;
   else break;
  }
  long moves=0;int median=nums[target];
  for(int value:nums)moves+=Math.abs((long)value-median);
  return (int)moves;
 }
 private void swap(int[] a,int i,int j){int t=a[i];a[i]=a[j];a[j]=t;}
}
