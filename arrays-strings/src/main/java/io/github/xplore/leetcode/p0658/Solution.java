package io.github.xplore.leetcode.p0658;

import java.util.*;
import java.math.*;

public class Solution {
 public List<Integer> findClosestElements(int[] arr,int k,int x) {
  int lo=0,hi=arr.length-k;
  while(lo<hi){
   int mid=(lo+hi)>>>1;
   if((long)x-arr[mid]>(long)arr[mid+k]-x)lo=mid+1;else hi=mid;
  }
  List<Integer> result=new ArrayList<>(k);
  for(int i=lo;i<lo+k;i++)result.add(arr[i]);
  return result;
 }
}
