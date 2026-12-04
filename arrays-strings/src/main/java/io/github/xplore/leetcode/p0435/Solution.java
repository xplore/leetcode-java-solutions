package io.github.xplore.leetcode.p0435;

import java.util.*;
import java.math.*;

public class Solution {
 public int eraseOverlapIntervals(int[][] intervals) {
  Arrays.sort(intervals,(a,b)->Integer.compare(a[1],b[1]));
  int end=intervals[0][1],removed=0;
  for(int i=1;i<intervals.length;i++){
   if(intervals[i][0]<end)removed++;
   else end=intervals[i][1];
  }
  return removed;
 }
}
