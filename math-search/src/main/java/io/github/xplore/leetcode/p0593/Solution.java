package io.github.xplore.leetcode.p0593;

import java.util.*;
import java.math.*;

// Approach: compute the 6 squared pairwise distances; for a square, 4 equal sides (smallest) and 2 equal diagonals (twice a side).
// Time: O(1), Space: O(1).
public class Solution {
 public boolean validSquare(int[] firstPoint,int[] secondPoint,int[] thirdPoint,int[] fourthPoint) {
  long[] distances={distance(firstPoint,secondPoint),distance(firstPoint,thirdPoint),distance(firstPoint,fourthPoint),
   distance(secondPoint,thirdPoint),distance(secondPoint,fourthPoint),distance(thirdPoint,fourthPoint)};
  Arrays.sort(distances);
  // Four equal positive sides and two equal diagonals of length 2 * side.
  return distances[0]>0 && distances[0]==distances[1] && distances[0]==distances[2]
   && distances[0]==distances[3] && distances[4]==distances[5] && distances[4]==2*distances[0];
 }
 private long distance(int[] firstValues,int[] secondValues){
  long xDelta=(long)firstValues[0]-secondValues[0],yDelta=(long)firstValues[1]-secondValues[1];return xDelta*xDelta+yDelta*yDelta;
 }
}
