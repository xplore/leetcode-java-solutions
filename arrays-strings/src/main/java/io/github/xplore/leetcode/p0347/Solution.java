package io.github.xplore.leetcode.p0347;

import java.util.*;
import java.math.*;

// Approach: quickselect on frequencies. Partition counts around a random pivot so the k most frequent elements end up at the front.
// Time: O(n) average, Space: O(n).
public class Solution {
 public int[] topKFrequent(int[] nums, int resultSize) {
  // Count occurrences.
  Map<Integer,Integer> counts=new HashMap<>();
  for(int num:nums) counts.put(num,counts.getOrDefault(num,0)+1);
  // Copy values and their frequencies into arrays for partitioning.
  int size=counts.size(), position=0;
  int[] values=new int[size], freq=new int[size];
  for(Map.Entry<Integer,Integer> entry:counts.entrySet()){
   values[position]=entry.getKey(); freq[position++]=entry.getValue();
  }
  int low=0,high=size-1,target=resultSize-1;
  java.util.Random random=new java.util.Random();
  while(low<high){
   // Three-way partition by frequency (higher first).
   int pivot=freq[low+random.nextInt(high-low+1)],lessEnd=low,index=low,greaterStart=high;
   while(index<=greaterStart){
    if(freq[index]>pivot){swap(values,index,lessEnd);swap(freq,index++,lessEnd++);}
    else if(freq[index]<pivot){swap(values,index,greaterStart);swap(freq,index,greaterStart--);}
    else index++;
   }
   // Narrow the range until the first k entries are the answer.
   if(target<lessEnd) high=lessEnd-1;
   else if(target>greaterStart) low=greaterStart+1;
   else break;
  }
  return Arrays.copyOf(values,resultSize);
 }
 private void swap(int[] firstValues,int index,int innerIndex){int target=firstValues[index];firstValues[index]=firstValues[innerIndex];firstValues[innerIndex]=target;}
}
