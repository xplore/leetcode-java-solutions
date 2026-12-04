package io.github.xplore.leetcode.p0378;

import java.util.*;
import java.math.*;

public class Solution {
 public int kthSmallest(int[][] matrix,int k) {
  int n=matrix.length,lo=matrix[0][0],hi=matrix[n-1][n-1];
  while(lo<hi){
   int mid=(int)(lo+((long)hi-lo)/2),count=0,row=n-1,col=0;
   while(row>=0 && col<n){
    if(matrix[row][col]<=mid){count+=row+1;col++;}
    else row--;
   }
   if(count<k)lo=mid+1;else hi=mid;
  }
  return lo;
 }
}
