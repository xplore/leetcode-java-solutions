package io.github.xplore.leetcode.p0417;

import java.util.*;
import java.math.*;

public class Solution {
 public List<List<Integer>> pacificAtlantic(int[][] heights) {
  int m=heights.length,n=heights[0].length;
  byte[] seen=new byte[m*n];int[] queue=new int[m*n];
  for(int ocean=1;ocean<=2;ocean++){
   int tail=0;
   for(int r=0;r<m;r++){
    int id=r*n+(ocean==1?0:n-1);
    if((seen[id]&ocean)==0){seen[id]|=ocean;queue[tail++]=id;}
   }
   for(int c=0;c<n;c++){
    int id=(ocean==1?0:m-1)*n+c;
    if((seen[id]&ocean)==0){seen[id]|=ocean;queue[tail++]=id;}
   }
   int[] dr={-1,1,0,0},dc={0,0,-1,1};
   for(int head=0;head<tail;head++){
    int id=queue[head],r=id/n,c=id%n;
    for(int d=0;d<4;d++){
     int nr=r+dr[d],nc=c+dc[d];
     if(nr<0 || nr>=m || nc<0 || nc>=n)continue;
     int next=nr*n+nc;
     if((seen[next]&ocean)==0 && heights[nr][nc]>=heights[r][c]){
      seen[next]|=ocean;queue[tail++]=next;
     }
    }
   }
  }
  List<List<Integer>> result=new ArrayList<>();
  for(int id=0;id<m*n;id++)if(seen[id]==3)result.add(Arrays.asList(id/n,id%n));
  return result;
 }
}
