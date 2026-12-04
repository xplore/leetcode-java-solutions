package io.github.xplore.leetcode.p0695;

import java.util.*;
import java.math.*;

public class Solution {
 public int maxAreaOfIsland(int[][] grid) {
  int m=grid.length,n=grid[0].length,best=0;
  int[] stack=new int[m*n],dr={-1,1,0,0},dc={0,0,-1,1};
  for(int r=0;r<m;r++)for(int c=0;c<n;c++){
   if(grid[r][c]==0)continue;
   int size=1,area=0;stack[0]=r*n+c;grid[r][c]=0;
   while(size>0){
    int id=stack[--size],row=id/n,col=id%n;area++;
    for(int d=0;d<4;d++){
     int nr=row+dr[d],nc=col+dc[d];
     if(nr>=0 && nr<m && nc>=0 && nc<n && grid[nr][nc]==1){
      grid[nr][nc]=0;stack[size++]=nr*n+nc;
     }
    }
   }
   best=Math.max(best,area);
  }
  return best;
 }
}
