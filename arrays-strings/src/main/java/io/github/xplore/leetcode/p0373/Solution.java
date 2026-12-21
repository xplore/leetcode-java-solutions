package io.github.xplore.leetcode.p0373;

import java.util.*;
import java.math.*;

// Approach: min-heap over pairs of indices (i, j) ordered by sum; start with (i, 0) for each i, pop the smallest and push (i, j+1).
// The shorter array is used for the heap seeds, and results are flipped back if arrays were swapped.
// Time: O(k log k), Space: O(k).
public class Solution {
 public List<List<Integer>> kSmallestPairs(int[] nums1,int[] nums2,int pairCount) {
  // Use the shorter array as the first one.
  boolean flipped=nums1.length>nums2.length;
  int[] firstValues=flipped?nums2:nums1,secondValues=flipped?nums1:nums2;
  PriorityQueue<int[]> heap=new PriorityQueue<>((item,otherItem)->Long.compare((long)firstValues[item[0]]+secondValues[item[1]],(long)firstValues[otherItem[0]]+secondValues[otherItem[1]]));
  // Seed with the first pair of each row.
  for(int index=0;index<Math.min(pairCount,firstValues.length);index++)heap.offer(new int[]{index,0});
  List<List<Integer>> result=new ArrayList<>(pairCount);
  while(result.size()<pairCount && !heap.isEmpty()){
   int[] pair=heap.poll();int firstNumber=firstValues[pair[0]],secondNumber=secondValues[pair[1]];
   result.add(flipped?Arrays.asList(secondNumber,firstNumber):Arrays.asList(firstNumber,secondNumber));
   // Advance the second index and keep going.
   if(++pair[1]<secondValues.length)heap.offer(pair);
  }
  return result;
 }
}
