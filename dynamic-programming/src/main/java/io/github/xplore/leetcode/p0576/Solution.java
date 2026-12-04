package io.github.xplore.leetcode.p0576;

import java.util.*;
import java.math.*;

public class Solution {
 public int findPaths(int m,int n,int maxMove,int startRow,int startColumn) {
  int[] previous=new int[m*n],current=new int[m*n];
  final int mod=1000000007;
  for(int move=1;move<=maxMove;move++){
   for(int r=0;r<m;r++)for(int c=0;c<n;c++){
    int id=r*n+c;
    long count=(r==0?1:previous[id-n])+(long)(r==m-1?1:previous[id+n]);
    count+=(c==0?1:previous[id-1])+(long)(c==n-1?1:previous[id+1]);
    current[id]=(int)(count%mod);
   }
   int[] temp=previous;previous=current;current=temp;
  }
  return previous[startRow*n+startColumn];
 }
}
