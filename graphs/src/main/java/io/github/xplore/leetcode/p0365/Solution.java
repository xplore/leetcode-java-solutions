package io.github.xplore.leetcode.p0365;

import java.util.*;
import java.math.*;

public class Solution {
 public boolean canMeasureWater(int x,int y,int target) {
  if((long)x+y<target)return false;
  while(y!=0){int r=x%y;x=y;y=r;}
  return target%x==0;
 }
}
