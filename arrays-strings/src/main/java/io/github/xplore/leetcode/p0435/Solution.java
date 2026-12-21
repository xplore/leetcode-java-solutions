package io.github.xplore.leetcode.p0435;

import java.util.*;
import java.math.*;

// Approach: greedy. Sort by end point; keep an interval if it starts at or after the last kept end, otherwise remove it.
// Time: O(n log n), Space: O(1).
public class Solution {
 public int eraseOverlapIntervals(int[][] intervals) {
  Arrays.sort(intervals,(first,second)->Integer.compare(first[1],second[1]));
  int end=intervals[0][1],removed=0;
  for(int intervalIndex=1;intervalIndex<intervals.length;intervalIndex++){
   // Overlaps the last kept interval: remove it.
   if(intervals[intervalIndex][0]<end)removed++;
   else end=intervals[intervalIndex][1];
  }
  return removed;
 }
}
