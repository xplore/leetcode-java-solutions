package io.github.xplore.leetcode.p0743;

import java.util.*;
import java.math.*;

public class Solution {
 public int networkDelayTime(int[][] times,int n,int k) {
  int[] head=new int[n+1],next=new int[times.length],distance=new int[n+1];
  Arrays.fill(head,-1);Arrays.fill(distance,Integer.MAX_VALUE);
  for(int i=0;i<times.length;i++){next[i]=head[times[i][0]];head[times[i][0]]=i;}
  boolean[] done=new boolean[n+1];distance[k]=0;int answer=0;
  for(int step=0;step<n;step++){
   int node=-1;
   for(int i=1;i<=n;i++)
    if(!done[i] && (node==-1 || distance[i]<distance[node]))node=i;
   if(distance[node]==Integer.MAX_VALUE)return -1;
   done[node]=true;answer=distance[node];
   for(int edge=head[node];edge!=-1;edge=next[edge]){
    int target=times[edge][1];
    distance[target]=Math.min(distance[target],distance[node]+times[edge][2]);
   }
  }
  return answer;
 }
}
