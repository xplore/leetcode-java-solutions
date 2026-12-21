package io.github.xplore.leetcode.p0542;

import java.util.*;
import java.math.*;

// Approach: two-pass DP. First pass uses the top and left neighbours, the second pass the bottom and right neighbours,
// so each cell gets the distance to the nearest 0.
// Time: O(m*n), Space: O(1) extra.
public class Solution {
 public int[][] updateMatrix(int[][] mat) {
  int rowCount=mat.length,columnCount=mat[0].length,inf=rowCount+columnCount;
  // Pass 1: from the top-left, distance via the top or left neighbour.
  for(int rowIndex=0;rowIndex<rowCount;rowIndex++)for(int columnIndex=0;columnIndex<columnCount;columnIndex++){
   if(mat[rowIndex][columnIndex]==0)continue;
   int top=rowIndex>0?mat[rowIndex-1][columnIndex]:inf,left=columnIndex>0?mat[rowIndex][columnIndex-1]:inf;
   mat[rowIndex][columnIndex]=Math.min(top,left)+1;
  }
  // Pass 2: from the bottom-right, distance via the bottom or right neighbour.
  for(int rowIndex=rowCount-1;rowIndex>=0;rowIndex--)for(int columnIndex=columnCount-1;columnIndex>=0;columnIndex--){
   if(rowIndex+1<rowCount)mat[rowIndex][columnIndex]=Math.min(mat[rowIndex][columnIndex],mat[rowIndex+1][columnIndex]+1);
   if(columnIndex+1<columnCount)mat[rowIndex][columnIndex]=Math.min(mat[rowIndex][columnIndex],mat[rowIndex][columnIndex+1]+1);
  }
  return mat;
 }
}
