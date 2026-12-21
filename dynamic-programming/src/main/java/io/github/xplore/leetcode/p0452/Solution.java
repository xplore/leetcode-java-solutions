package io.github.xplore.leetcode.p0452;

import java.util.*;
import java.math.*;

// Approach: greedy interval stabbing. Sort by end; shoot at the end of the first balloon and skip every balloon starting before it.
// Time: O(n log n), Space: O(1).
public class Solution {
 public int findMinArrowShots(int[][] points) {
  Arrays.sort(points,(first,second)->Integer.compare(first[1],second[1]));
  int arrows=1,end=points[0][1];
  for(int pointIndex=1;pointIndex<points.length;pointIndex++)
   // Balloon starts after the last arrow: a new arrow is needed at its end.
   if(points[pointIndex][0]>end){arrows++;end=points[pointIndex][1];}
  return arrows;
 }
}
