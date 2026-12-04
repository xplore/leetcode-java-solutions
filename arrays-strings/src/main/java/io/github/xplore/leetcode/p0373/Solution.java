package io.github.xplore.leetcode.p0373;

import java.util.*;
import java.math.*;

public class Solution {
 public List<List<Integer>> kSmallestPairs(int[] nums1,int[] nums2,int k) {
  boolean flipped=nums1.length>nums2.length;
  int[] a=flipped?nums2:nums1,b=flipped?nums1:nums2;
  PriorityQueue<int[]> heap=new PriorityQueue<>((x,y)->Long.compare((long)a[x[0]]+b[x[1]],(long)a[y[0]]+b[y[1]]));
  for(int i=0;i<Math.min(k,a.length);i++)heap.offer(new int[]{i,0});
  List<List<Integer>> result=new ArrayList<>(k);
  while(result.size()<k && !heap.isEmpty()){
   int[] pair=heap.poll();int x=a[pair[0]],y=b[pair[1]];
   result.add(flipped?Arrays.asList(y,x):Arrays.asList(x,y));
   if(++pair[1]<b.length)heap.offer(pair);
  }
  return result;
 }
}
