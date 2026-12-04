package io.github.xplore.leetcode.p0542;

import java.util.*;
import java.math.*;

public class Solution {
 public int[][] updateMatrix(int[][] mat) {
  int m=mat.length,n=mat[0].length,inf=m+n;
  for(int r=0;r<m;r++)for(int c=0;c<n;c++){
   if(mat[r][c]==0)continue;
   int top=r>0?mat[r-1][c]:inf,left=c>0?mat[r][c-1]:inf;
   mat[r][c]=Math.min(top,left)+1;
  }
  for(int r=m-1;r>=0;r--)for(int c=n-1;c>=0;c--){
   if(r+1<m)mat[r][c]=Math.min(mat[r][c],mat[r+1][c]+1);
   if(c+1<n)mat[r][c]=Math.min(mat[r][c],mat[r][c+1]+1);
  }
  return mat;
 }
}
