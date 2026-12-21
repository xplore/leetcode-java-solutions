package io.github.xplore.leetcode.p0365;

import java.util.*;
import java.math.*;

// Approach: number theory (Bezout). The target is reachable iff it does not exceed x + y and is a multiple of gcd(x, y).
// Time: O(log min(x, y)), Space: O(1).
public class Solution {
 public boolean canMeasureWater(int firstCapacity,int secondCapacity,int target) {
  if((long)firstCapacity+secondCapacity<target)return false;
  // Euclid's algorithm computes the gcd in xCoordinate.
  while(secondCapacity!=0){int right=firstCapacity%secondCapacity;firstCapacity=secondCapacity;secondCapacity=right;}
  return target%firstCapacity==0;
 }
}
