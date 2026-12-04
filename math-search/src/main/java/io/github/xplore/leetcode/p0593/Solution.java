package io.github.xplore.leetcode.p0593;

import java.util.*;
import java.math.*;

public class Solution {
 public boolean validSquare(int[] p1,int[] p2,int[] p3,int[] p4) {
  long[] distances={distance(p1,p2),distance(p1,p3),distance(p1,p4),
   distance(p2,p3),distance(p2,p4),distance(p3,p4)};
  Arrays.sort(distances);
  return distances[0]>0 && distances[0]==distances[1] && distances[0]==distances[2]
   && distances[0]==distances[3] && distances[4]==distances[5] && distances[4]==2*distances[0];
 }
 private long distance(int[] a,int[] b){
  long dx=(long)a[0]-b[0],dy=(long)a[1]-b[1];return dx*dx+dy*dy;
 }
}
