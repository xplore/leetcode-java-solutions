package io.github.xplore.leetcode.p0528;

import java.util.*;
import java.math.*;

public class Solution {
 private final int[] prefix;
 private final java.util.Random random=new java.util.Random();
 public Solution(int[] w){
  prefix=w.clone();
  for(int i=1;i<prefix.length;i++)prefix[i]+=prefix[i-1];
 }
 public int pickIndex(){
  int target=random.nextInt(prefix[prefix.length-1])+1,lo=0,hi=prefix.length-1;
  while(lo<hi){
   int mid=(lo+hi)>>>1;
   if(prefix[mid]<target)lo=mid+1;else hi=mid;
  }
  return lo;
 }
}
