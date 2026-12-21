package io.github.xplore.leetcode.p0478;

import java.util.*;
import java.math.*;

// Approach: rejection sampling - pick a random point in the bounding square and retry until it falls inside the unit circle, then scale and shift.
// Time: O(1) expected, Space: O(1).
public class Solution {
 private final double radius,x,y;
 private final java.util.Random random=new java.util.Random();
 public Solution(double radius,double x_center,double y_center){
  this.radius=radius;x=x_center;y=y_center;
 }
 public double[] randPoint(){
  double xDelta,yDelta;
  // Retry until the point is inside the circle.
  do{xDelta=2*random.nextDouble()-1;yDelta=2*random.nextDouble()-1;}
  while(xDelta*xDelta+yDelta*yDelta>1);
  return new double[]{x+radius*xDelta,y+radius*yDelta};
 }
}
