package io.github.xplore.leetcode.p0447;

import java.util.*;
import java.math.*;

// Approach: for every point, count how many other points are at each distance; each pair of equal distances makes two boomerangs.
// Time: O(n^2), Space: O(n).
public class Solution {
 public int numberOfBoomerangs(int[][] points) {
  int total=0;
  Map<Long,Integer> counts=new HashMap<>();
  for(int pointIndex=0;pointIndex<points.length;pointIndex++){
   counts.clear();
   for(int innerIndex=0;innerIndex<points.length;innerIndex++){
    if(pointIndex==innerIndex)continue;
    long xDelta=(long)points[pointIndex][0]-points[innerIndex][0],yDelta=(long)points[pointIndex][1]-points[innerIndex][1];
    long distance=xDelta*xDelta+yDelta*yDelta;
    int count=counts.getOrDefault(distance,0);
    // Each earlier point at the same distance forms 2 ordered boomerangs.
    total+=2*count;counts.put(distance,count+1);
   }
  }
  return total;
 }
}
