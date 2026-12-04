package io.github.xplore.leetcode.p0498;

import java.util.*;
import java.math.*;

public class Solution {
 public int[] findDiagonalOrder(int[][] mat) {
  int m=mat.length,n=mat[0].length,index=0;
  int[] result=new int[m*n];
  for(int sum=0;sum<m+n-1;sum++){
   int low=Math.max(0,sum-n+1),high=Math.min(m-1,sum);
   if((sum&1)==0)
    for(int r=high;r>=low;r--)result[index++]=mat[r][sum-r];
   else
    for(int r=low;r<=high;r++)result[index++]=mat[r][sum-r];
  }
  return result;
 }
}
