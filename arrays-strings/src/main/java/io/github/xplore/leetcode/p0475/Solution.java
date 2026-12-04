package io.github.xplore.leetcode.p0475;

import java.util.*;
import java.math.*;

public class Solution {
 public int findRadius(int[] houses,int[] heaters) {
  Arrays.sort(heaters);
  int radius=0;
  for(int house:houses){
   int lo=0,hi=heaters.length;
   while(lo<hi){int mid=(lo+hi)>>>1;if(heaters[mid]<house)lo=mid+1;else hi=mid;}
   int distance=Integer.MAX_VALUE;
   if(lo<heaters.length)distance=heaters[lo]-house;
   if(lo>0)distance=Math.min(distance,house-heaters[lo-1]);
   radius=Math.max(radius,distance);
  }
  return radius;
 }
}
