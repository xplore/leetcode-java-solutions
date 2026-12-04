package io.github.xplore.leetcode.p0478;

import java.util.*;
import java.math.*;

public class Solution {
 private final double radius,x,y;
 private final java.util.Random random=new java.util.Random();
 public Solution(double radius,double x_center,double y_center){
  this.radius=radius;x=x_center;y=y_center;
 }
 public double[] randPoint(){
  double dx,dy;
  do{dx=2*random.nextDouble()-1;dy=2*random.nextDouble()-1;}
  while(dx*dx+dy*dy>1);
  return new double[]{x+radius*dx,y+radius*dy};
 }
}
