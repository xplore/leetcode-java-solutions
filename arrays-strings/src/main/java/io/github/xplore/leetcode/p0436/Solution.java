package io.github.xplore.leetcode.p0436;

import java.util.*;
import java.math.*;

public class Solution {
 public int[] findRightInterval(int[][] intervals) {
  int n=intervals.length;long[] starts=new long[n];
  for(int i=0;i<n;i++)starts[i]=((long)intervals[i][0]<<32)|(i&0xffffffffL);
  Arrays.sort(starts);int[] answer=new int[n];
  for(int i=0;i<n;i++){
   int lo=0,hi=n;
   while(lo<hi){
    int mid=(lo+hi)>>>1;
    if((starts[mid]>>32)<intervals[i][1])lo=mid+1;else hi=mid;
   }
   answer[i]=lo==n?-1:(int)starts[lo];
  }
  return answer;
 }
}
