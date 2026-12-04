package io.github.xplore.leetcode.p0347;

import java.util.*;
import java.math.*;

public class Solution {
 public int[] topKFrequent(int[] nums, int k) {
  Map<Integer,Integer> counts=new HashMap<>();
  for(int x:nums) counts.put(x,counts.getOrDefault(x,0)+1);
  int size=counts.size(), p=0;
  int[] values=new int[size], freq=new int[size];
  for(Map.Entry<Integer,Integer> e:counts.entrySet()){
   values[p]=e.getKey(); freq[p++]=e.getValue();
  }
  int lo=0,hi=size-1,target=k-1;
  java.util.Random random=new java.util.Random();
  while(lo<hi){
   int pivot=freq[lo+random.nextInt(hi-lo+1)],lt=lo,i=lo,gt=hi;
   while(i<=gt){
    if(freq[i]>pivot){swap(values,i,lt);swap(freq,i++,lt++);}
    else if(freq[i]<pivot){swap(values,i,gt);swap(freq,i,gt--);}
    else i++;
   }
   if(target<lt) hi=lt-1;
   else if(target>gt) lo=gt+1;
   else break;
  }
  return Arrays.copyOf(values,k);
 }
 private void swap(int[] a,int i,int j){int t=a[i];a[i]=a[j];a[j]=t;}
}
