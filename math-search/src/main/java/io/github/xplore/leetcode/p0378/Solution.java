package io.github.xplore.leetcode.p0378;

import java.util.*;
import java.math.*;

// Approach: binary search on the answer value; count entries <= mid by walking the matrix from the bottom-left corner.
// Time: O(n log(max - min)), Space: O(1).
public class Solution {
 public int kthSmallest(int[][] matrix,int rank) {
  int rowCount=matrix.length,low=matrix[0][0],high=matrix[rowCount-1][rowCount-1];
  while(low<high){
   // Count elements <= mid with a staircase walk.
   int mid=(int)(low+((long)high-low)/2),count=0,row=rowCount-1,col=0;
   while(row>=0 && col<rowCount){
    if(matrix[row][col]<=mid){count+=row+1;col++;}
    else row--;
   }
   // Not enough elements below mid: the answer is larger.
   if(count<rank)low=mid+1;else high=mid;
  }
  return low;
 }
}
