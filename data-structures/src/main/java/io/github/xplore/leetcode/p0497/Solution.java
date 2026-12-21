package io.github.xplore.leetcode.p0497;

import java.util.*;
import java.math.*;

// Approach: prefix sums of the rectangles' point counts; pick a random index, find its rectangle by binary search, then map the offset to a point.
// Time: O(log n) per pick, Space: O(n).
public class Solution {
 private final int[][] rects;
 private final int[] prefix;
 private final java.util.Random random=new java.util.Random();
 public Solution(int[][] rects){
  this.rects=rects;prefix=new int[rects.length+1];
  for(int rectIndex=0;rectIndex<rects.length;rectIndex++)
   prefix[rectIndex+1]=prefix[rectIndex]+(rects[rectIndex][2]-rects[rectIndex][0]+1)*(rects[rectIndex][3]-rects[rectIndex][1]+1);
 }
 public int[] pick(){
  // Random point index across all rectangles.
  int index=random.nextInt(prefix[rects.length]),low=0,high=rects.length;
  while(low<high){
   int mid=(low+high)>>>1;
   if(prefix[mid+1]<=index)low=mid+1;else high=mid;
  }
  int[] rectangle=rects[low];
  // Position inside the chosen rectangle.
  int offset=index-prefix[low],width=rectangle[2]-rectangle[0]+1;
  return new int[]{rectangle[0]+offset%width,rectangle[1]+offset/width};
 }
}
