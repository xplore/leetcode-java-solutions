package io.github.xplore.leetcode.p0498;

import java.util.*;
import java.math.*;

// Approach: iterate over diagonals (by row + column = sum); alternate the direction of traversal.
// Time: O(m*n), Space: O(1) extra.
public class Solution {
 public int[] findDiagonalOrder(int[][] mat) {
  int rowCount=mat.length,columnCount=mat[0].length,index=0;
  int[] result=new int[rowCount*columnCount];
  for(int sum=0;sum<rowCount+columnCount-1;sum++){
   int low=Math.max(0,sum-columnCount+1),high=Math.min(rowCount-1,sum);
   // Even diagonals go up-right (from the bottom row up).
   if((sum&1)==0)
    for(int rightIndex=high;rightIndex>=low;rightIndex--)result[index++]=mat[rightIndex][sum-rightIndex];
   // Odd diagonals go down-left.
   else
    for(int rightIndex=low;rightIndex<=high;rightIndex++)result[index++]=mat[rightIndex][sum-rightIndex];
  }
  return result;
 }
}
