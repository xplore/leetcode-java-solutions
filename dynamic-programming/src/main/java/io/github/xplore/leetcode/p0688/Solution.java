package io.github.xplore.leetcode.p0688;

import java.util.*;
import java.math.*;

public class Solution {
 public double knightProbability(int n,int k,int row,int column) {
  double[] previous=new double[n*n],current=new double[n*n];
  Arrays.fill(previous,1.0);
  int[] dr={-2,-2,-1,-1,1,1,2,2},dc={-1,1,-2,2,-2,2,-1,1};
  for(int move=0;move<k;move++){
   for(int r=0;r<n;r++)for(int c=0;c<n;c++){
    double probability=0;
    for(int d=0;d<8;d++){
     int nr=r+dr[d],nc=c+dc[d];
     if(nr>=0 && nr<n && nc>=0 && nc<n)probability+=previous[nr*n+nc];
    }
    current[r*n+c]=probability/8;
   }
   double[] temp=previous;previous=current;current=temp;
  }
  return previous[row*n+column];
 }
}
