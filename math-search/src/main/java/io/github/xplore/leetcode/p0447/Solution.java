package io.github.xplore.leetcode.p0447;

import java.util.*;
import java.math.*;

public class Solution {
 public int numberOfBoomerangs(int[][] points) {
  int total=0;
  Map<Long,Integer> counts=new HashMap<>();
  for(int i=0;i<points.length;i++){
   counts.clear();
   for(int j=0;j<points.length;j++){
    if(i==j)continue;
    long dx=(long)points[i][0]-points[j][0],dy=(long)points[i][1]-points[j][1];
    long distance=dx*dx+dy*dy;
    int count=counts.getOrDefault(distance,0);
    total+=2*count;counts.put(distance,count+1);
   }
  }
  return total;
 }
}
