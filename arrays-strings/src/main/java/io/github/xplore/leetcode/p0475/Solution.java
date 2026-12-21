package io.github.xplore.leetcode.p0475;

import java.util.*;
import java.math.*;

// Approach: sort heaters; for each house binary search the nearest heater on each side; the answer is the largest of these minimum distances.
// Time: O((n + m) log m), Space: O(1).
public class Solution {
 public int findRadius(int[] houses,int[] heaters) {
  Arrays.sort(heaters);
  int radius=0;
  for(int house:houses){
   int low=0,high=heaters.length;
   // First heater at or after the house.
   while(low<high){int mid=(low+high)>>>1;if(heaters[mid]<house)low=mid+1;else high=mid;}
   int distance=Integer.MAX_VALUE;
   if(low<heaters.length)distance=heaters[low]-house;
   // Compare with the closest heater on the left.
   if(low>0)distance=Math.min(distance,house-heaters[low-1]);
   radius=Math.max(radius,distance);
  }
  return radius;
 }
}
